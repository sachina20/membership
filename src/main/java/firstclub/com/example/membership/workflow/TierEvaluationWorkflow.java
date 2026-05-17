package firstclub.com.example.membership.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface TierEvaluationWorkflow {
    @WorkflowMethod
    void execute(String membershipId, String userId);
}
