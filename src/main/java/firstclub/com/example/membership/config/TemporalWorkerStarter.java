package firstclub.com.example.membership.config;

import firstclub.com.example.membership.activity.MembershipActivityImpl;
import firstclub.com.example.membership.workflow.MembershipExpiryWorkflowImpl;
import firstclub.com.example.membership.workflow.MembershipWorkflowImpl;
import firstclub.com.example.membership.workflow.TierEvaluationWorkflowImpl;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TemporalWorkerStarter implements ApplicationRunner {

    private final WorkerFactory workerFactory;
    private final MembershipActivityImpl membershipActivity;

    @Value("${temporal.task-queue}")
    private String taskQueue;

    @Override
    public void run(ApplicationArguments args) {
        Worker worker = workerFactory.newWorker(taskQueue);
        worker.registerWorkflowImplementationTypes(
                MembershipWorkflowImpl.class,
                MembershipExpiryWorkflowImpl.class,
                TierEvaluationWorkflowImpl.class
        );
        worker.registerActivitiesImplementations(membershipActivity);
        workerFactory.start();
    }
}
