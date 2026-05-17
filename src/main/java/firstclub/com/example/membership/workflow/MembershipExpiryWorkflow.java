package firstclub.com.example.membership.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface MembershipExpiryWorkflow {
    @WorkflowMethod
    void execute(String membershipId, long expiryEpochMillis);
}
