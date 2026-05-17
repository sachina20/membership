package firstclub.com.example.membership.entity;

import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.TierCriteriaType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document(collection = "tier_criteria")
public class TierCriteriaEntity {
    @Id
    private String criteriaId;
    private MembershipTier tier;
    private TierCriteriaType criteriaType;
    private Integer minOrderCount;
    private BigDecimal minOrderValue;
    private String cohortIdentifier;
    private boolean active;
    private Instant createdAt;
}
