package firstclub.com.example.membership.workflow;

import firstclub.com.example.membership.activity.MembershipActivity;
import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.strategy.UserTierContext;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class TierEvaluationWorkflowImpl implements TierEvaluationWorkflow {

    private final MembershipActivity activity = Workflow.newActivityStub(
            MembershipActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build()
    );

    @Override
    public void execute(String membershipId, String userId) {
        while (true) {
            Workflow.sleep(Duration.ofDays(30));
            //Workflow.sleep(Duration.ofSeconds(120)); for testing purpose you can make it to 2 minute to check evalution
            MembershipStatus status = activity.getMembershipStatus(membershipId);
            if (status == MembershipStatus.EXPIRED || status == MembershipStatus.CANCELLED) {
                break;
            }

            UserTierContext ctx = activity.buildUserTierContext(userId);
            MembershipTier newTier = activity.evaluateTier(userId, ctx);
            activity.updateMembershipTier(membershipId, newTier);
        }
    }
}
