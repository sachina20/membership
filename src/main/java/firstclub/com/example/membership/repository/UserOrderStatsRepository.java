package firstclub.com.example.membership.repository;

import firstclub.com.example.membership.entity.UserOrderStatsEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserOrderStatsRepository extends MongoRepository<UserOrderStatsEntity, String> {
    Optional<UserOrderStatsEntity> findByUserId(String userId);
}
