package firstclub.com.example.membership.workflow;

import firstclub.com.example.membership.activity.MembershipActivity;
import firstclub.com.example.membership.request.SubscribeRequest;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class MembershipWorkflowImpl implements MembershipWorkflow {

    private final MembershipActivity activity = Workflow.newActivityStub(
            MembershipActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build()
    );

    @Override
    public String execute(SubscribeRequest request) {
        String membershipId = activity.createMembership(request);
        activity.processPayment(membershipId);
        activity.activateMembership(membershipId);
        activity.startExpiryWorkflow(membershipId);
        activity.startTierEvaluationWorkflow(membershipId, request.getUserId());
        return membershipId;
    }
}
