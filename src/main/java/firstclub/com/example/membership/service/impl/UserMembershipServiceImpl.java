package firstclub.com.example.membership.service.impl;

import firstclub.com.example.membership.adaptor.MembershipAdaptor;
import firstclub.com.example.membership.entity.UserMembershipEntity;
import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.PlanStatus;
import firstclub.com.example.membership.exception.MembershipError;
import firstclub.com.example.membership.exception.MembershipException;
import firstclub.com.example.membership.repository.MembershipPlanRepository;
import firstclub.com.example.membership.repository.UserMembershipRepository;
import firstclub.com.example.membership.request.CancelMembershipRequest;
import firstclub.com.example.membership.request.SubscribeRequest;
import firstclub.com.example.membership.request.TierChangeRequest;
import firstclub.com.example.membership.response.UserMembershipResponse;
import firstclub.com.example.membership.service.UserMembershipService;
import firstclub.com.example.membership.workflow.MembershipWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.client.WorkflowStub;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserMembershipServiceImpl implements UserMembershipService {

    private final WorkflowClient workflowClient;
    private final UserMembershipRepository membershipRepository;
    private final MembershipPlanRepository planRepository;
    private final ConcurrentHashMap<String, Object> userLocks = new ConcurrentHashMap<>();

    @Value("${temporal.task-queue}")
    private String taskQueue;

    @Override
    public UserMembershipResponse subscribe(SubscribeRequest request) {
        Object lock = userLocks.computeIfAbsent(request.getUserId(), k -> new Object());
        synchronized (lock) {
            membershipRepository.findByUserIdAndStatus(request.getUserId(), MembershipStatus.ACTIVE)
                    .ifPresent(m -> { throw new MembershipException(MembershipError.MEMBERSHIP_ALREADY_ACTIVE); });

            planRepository.findById(request.getPlanId())
                    .filter(p -> p.getStatus() == PlanStatus.ACTIVE)
                    .orElseThrow(() -> new MembershipException(MembershipError.PLAN_NOT_FOUND));

            String workflowId = "membership-" + request.getUserId() + "-" + request.getPlanId() + "-" + UUID.randomUUID();
            WorkflowOptions options = WorkflowOptions.newBuilder()
                    .setWorkflowId(workflowId)
                    .setTaskQueue(taskQueue)
                    .build();

            MembershipWorkflow workflow = workflowClient.newWorkflowStub(MembershipWorkflow.class, options);
            try {
                String membershipId = workflow.execute(request);
                return membershipRepository.findById(membershipId)
                        .map(MembershipAdaptor::toResponse)
                        .orElseThrow(() -> new MembershipException(MembershipError.MEMBERSHIP_NOT_FOUND));
            } catch (MembershipException e) {
                throw e;
            } catch (Exception e) {
                throw new MembershipException(MembershipError.WORKFLOW_ERROR);
            }
        }
    }

    @Override
    public UserMembershipResponse upgradeTier(String membershipId, TierChangeRequest request) {
        UserMembershipEntity membership = findActiveOrThrow(membershipId);
        if (request.getTargetTier().getRank() <= membership.getTier().getRank()) {
            throw new MembershipException(MembershipError.INVALID_TIER_TRANSITION,
                    "Target tier must be higher than current tier for an upgrade");
        }
        membership.setTier(request.getTargetTier());
        membership.setUpdatedAt(Instant.now());
        return MembershipAdaptor.toResponse(membershipRepository.save(membership));
    }

    @Override
    public UserMembershipResponse downgradeTier(String membershipId, TierChangeRequest request) {
        UserMembershipEntity membership = findActiveOrThrow(membershipId);
        if (request.getTargetTier().getRank() >= membership.getTier().getRank()) {
            throw new MembershipException(MembershipError.INVALID_TIER_TRANSITION,
                    "Target tier must be lower than current tier for a downgrade");
        }
        membership.setTier(request.getTargetTier());
        membership.setUpdatedAt(Instant.now());
        return MembershipAdaptor.toResponse(membershipRepository.save(membership));
    }

    @Override
    public void cancelMembership(String membershipId, CancelMembershipRequest request) {
        UserMembershipEntity membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new MembershipException(MembershipError.MEMBERSHIP_NOT_FOUND));

        if (membership.getStatus() != MembershipStatus.ACTIVE
                && membership.getStatus() != MembershipStatus.PENDING) {
            throw new MembershipException(MembershipError.CANCELLATION_NOT_ALLOWED);
        }

        membership.setStatus(MembershipStatus.CANCELLED);
        membership.setCancellationReason(request.getReason());
        membership.setUpdatedAt(Instant.now());
        membershipRepository.save(membership);

        terminateWorkflow(membership.getExpiryWorkflowId(), "Membership cancelled");
        terminateWorkflow(membership.getTierEvalWorkflowId(), "Membership cancelled");
    }

    @Override
    public UserMembershipResponse getActiveMembership(String userId) {
        return membershipRepository.findByUserIdAndStatus(userId, MembershipStatus.ACTIVE)
                .map(MembershipAdaptor::toResponse)
                .orElseThrow(() -> new MembershipException(MembershipError.MEMBERSHIP_NOT_FOUND,
                        "No active membership found for user: " + userId));
    }

    @Override
    public List<UserMembershipResponse> getMembershipHistory(String userId) {
        return membershipRepository.findByUserId(userId).stream()
                .map(MembershipAdaptor::toResponse)
                .collect(Collectors.toList());
    }

    private UserMembershipEntity findActiveOrThrow(String membershipId) {
        UserMembershipEntity membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new MembershipException(MembershipError.MEMBERSHIP_NOT_FOUND));
        if (membership.getStatus() != MembershipStatus.ACTIVE) {
            throw new MembershipException(MembershipError.INVALID_TIER_TRANSITION,
                    "Tier changes are only allowed on active memberships");
        }
        return membership;
    }

    private void terminateWorkflow(String workflowId, String reason) {
        if (workflowId == null) return;
        try {
            WorkflowStub stub = workflowClient.newUntypedWorkflowStub(workflowId);
            stub.terminate(reason);
        } catch (Exception ignored) {
            // Workflow may have already completed
        }
    }
}
