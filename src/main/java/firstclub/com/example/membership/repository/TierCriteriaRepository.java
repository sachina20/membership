package firstclub.com.example.membership.repository;

import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TierCriteriaRepository extends MongoRepository<TierCriteriaEntity, String> {
    List<TierCriteriaEntity> findByActive(boolean active);
    List<TierCriteriaEntity> findByTier(MembershipTier tier);
}
