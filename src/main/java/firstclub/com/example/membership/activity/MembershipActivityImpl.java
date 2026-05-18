package firstclub.com.example.membership.activity;

import firstclub.com.example.membership.entity.UserMembershipEntity;
import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.repository.MembershipPlanRepository;
import firstclub.com.example.membership.repository.UserMembershipRepository;
import firstclub.com.example.membership.request.SubscribeRequest;
import firstclub.com.example.membership.service.TierEligibilityService;
import firstclub.com.example.membership.strategy.UserTierContext;
import firstclub.com.example.membership.workflow.MembershipExpiryWorkflow;
import firstclub.com.example.membership.workflow.TierEvaluationWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MembershipActivityImpl implements MembershipActivity {

    private final UserMembershipRepository membershipRepository;
    private final MembershipPlanRepository planRepository;
    private final TierEligibilityService tierEligibilityService;
    private final WorkflowClient workflowClient;

    @Value("${temporal.task-queue}")
    private String taskQueue;

    @Override
    public String createMembership(SubscribeRequest request) {
        var plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found: " + request.getPlanId()));

        UserMembershipEntity entity = new UserMembershipEntity();
        entity.setMembershipId(UUID.randomUUID().toString());
        entity.setUserId(request.getUserId());
        entity.setPlanId(request.getPlanId());
        entity.setTier(request.getTier());
        entity.setTenure(plan.getTenure());
        entity.setStatus(MembershipStatus.PENDING);
        entity.setAutoRenew(false);
        entity.setCreatedAt(Instant.now());
        entity.setUpdatedAt(Instant.now());

        return membershipRepository.save(entity).getMembershipId();
    }

    @Override
    public String processPayment(String membershipId) {
        UserMembershipEntity membership = findOrThrow(membershipId);
        var plan = planRepository.findById(membership.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        java.math.BigDecimal amount = plan.getPriceByTier().get(membership.getTier());
        String paymentId = "PAY-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // Dummy payment — in production, integrate with a payment gateway here
        System.out.printf("[PAYMENT] paymentId=%s userId=%s membershipId=%s tier=%s amount=₹%s status=SUCCESS%n",
                paymentId, membership.getUserId(), membershipId, membership.getTier(), amount);

        return paymentId;
    }

    @Override
    public void activateMembership(String membershipId) {
        UserMembershipEntity membership = findOrThrow(membershipId);

        Instant now = Instant.now();
        Instant expiry = now.plus(Duration.ofDays(membership.getTenure().getDurationDays()));

        membership.setStatus(MembershipStatus.ACTIVE);
        membership.setStartDate(now);
        membership.setExpiryDate(expiry);
        membership.setUpdatedAt(now);

        membershipRepository.save(membership);
    }

    @Override
    public void startExpiryWorkflow(String membershipId) {
        UserMembershipEntity membership = findOrThrow(membershipId);
        long expiryEpochMillis = membership.getExpiryDate().toEpochMilli();

        String expiryWorkflowId = "expiry-" + membershipId;
        MembershipExpiryWorkflow expiryWf = workflowClient.newWorkflowStub(
                MembershipExpiryWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setWorkflowId(expiryWorkflowId)
                        .setTaskQueue(taskQueue)
                        .build()
        );
        WorkflowClient.start(expiryWf::execute, membershipId, expiryEpochMillis);

        membership.setExpiryWorkflowId(expiryWorkflowId);
        membership.setUpdatedAt(Instant.now());
        membershipRepository.save(membership);
    }

    @Override
    public void startTierEvaluationWorkflow(String membershipId, String userId) {
        String tierEvalWorkflowId = "tier-eval-" + membershipId;
        TierEvaluationWorkflow tierEvalWf = workflowClient.newWorkflowStub(
                TierEvaluationWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setWorkflowId(tierEvalWorkflowId)
                        .setTaskQueue(taskQueue)
                        .build()
        );
        WorkflowClient.start(tierEvalWf::execute, membershipId, userId);

        UserMembershipEntity membership = findOrThrow(membershipId);
        membership.setTierEvalWorkflowId(tierEvalWorkflowId);
        membership.setUpdatedAt(Instant.now());
        membershipRepository.save(membership);
    }

    @Override
    public void expireMembership(String membershipId) {
        UserMembershipEntity membership = findOrThrow(membershipId);
        if (membership.getStatus() == MembershipStatus.CANCELLED) {
            return;
        }
        membership.setStatus(MembershipStatus.EXPIRED);
        membership.setUpdatedAt(Instant.now());
        membershipRepository.save(membership);
    }

    @Override
    public MembershipStatus getMembershipStatus(String membershipId) {
        return membershipRepository.findById(membershipId)
                .map(UserMembershipEntity::getStatus)
                .orElse(MembershipStatus.EXPIRED);
    }

    @Override
    public UserTierContext buildUserTierContext(String userId) {
        return tierEligibilityService.getUserTierContext(userId);
    }

    @Override
    public MembershipTier evaluateTier(String userId, UserTierContext ctx) {
        return tierEligibilityService.evaluateEligibleTier(userId, ctx);
    }

    @Override
    public void updateMembershipTier(String membershipId, MembershipTier newTier) {
        UserMembershipEntity membership = findOrThrow(membershipId);
        membership.setTier(newTier);
        membership.setUpdatedAt(Instant.now());
        membershipRepository.save(membership);
    }

    private UserMembershipEntity findOrThrow(String membershipId) {
        return membershipRepository.findById(membershipId)
                .orElseThrow(() -> new RuntimeException("Membership not found: " + membershipId));
    }
}
