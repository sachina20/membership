package firstclub.com.example.membership.repository;

import firstclub.com.example.membership.entity.BenefitConfigEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BenefitConfigRepository extends MongoRepository<BenefitConfigEntity, String> {
    Optional<BenefitConfigEntity> findByTier(MembershipTier tier);
}
