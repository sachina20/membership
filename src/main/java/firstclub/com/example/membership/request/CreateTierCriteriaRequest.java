package firstclub.com.example.membership.request;

import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.TierCriteriaType;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class CreateTierCriteriaRequest {
    private MembershipTier tier;
    private TierCriteriaType criteriaType;
    private Integer minOrderCount;
    private BigDecimal minOrderValue;
    private String cohortIdentifier;
}
