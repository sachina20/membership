package firstclub.com.example.membership.workflow;

import firstclub.com.example.membership.request.SubscribeRequest;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface MembershipWorkflow {
    @WorkflowMethod
    String execute(SubscribeRequest request);
}
