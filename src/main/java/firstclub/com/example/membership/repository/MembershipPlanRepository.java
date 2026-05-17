package firstclub.com.example.membership.repository;

import firstclub.com.example.membership.entity.MembershipPlanEntity;
import firstclub.com.example.membership.enums.PlanStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MembershipPlanRepository extends MongoRepository<MembershipPlanEntity, String> {
    List<MembershipPlanEntity> findByStatus(PlanStatus status);
}
