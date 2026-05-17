package firstclub.com.example.membership.repository;

import firstclub.com.example.membership.entity.UserMembershipEntity;
import firstclub.com.example.membership.enums.MembershipStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserMembershipRepository extends MongoRepository<UserMembershipEntity, String> {
    Optional<UserMembershipEntity> findByUserIdAndStatus(String userId, MembershipStatus status);
    List<UserMembershipEntity> findByUserId(String userId);
}
