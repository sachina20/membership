package firstclub.com.example.membership.entity;

import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "user_memberships")
public class UserMembershipEntity {
    @Id
    private String membershipId;
    @Indexed
    private String userId;
    private String planId;
    private MembershipTier tier;
    private MembershipTenure tenure;
    private MembershipStatus status;
    private Instant startDate;
    private Instant expiryDate;
    private boolean autoRenew;
    private String cancellationReason;
    private String expiryWorkflowId;
    private String tierEvalWorkflowId;
    @Version
    private Long version;
    private Instant createdAt;
    private Instant updatedAt;
}
