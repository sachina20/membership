package firstclub.com.example.membership.workflow;

import firstclub.com.example.membership.activity.MembershipActivity;
import firstclub.com.example.membership.enums.MembershipStatus;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class MembershipExpiryWorkflowImpl implements MembershipExpiryWorkflow {

    private final MembershipActivity activity = Workflow.newActivityStub(
            MembershipActivity.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofSeconds(30))
                    .build()
    );

    @Override
    public void execute(String membershipId, long expiryEpochMillis) {
        long now = Workflow.currentTimeMillis();
        long sleepMs = expiryEpochMillis - now;
        if (sleepMs > 0) {
            Workflow.sleep(Duration.ofMillis(sleepMs));
        }

        MembershipStatus status = activity.getMembershipStatus(membershipId);
        if (status != MembershipStatus.CANCELLED) {
            activity.expireMembership(membershipId);
        }
    }
}
