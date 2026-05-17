package firstclub.com.example.membership.response;

import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TierEligibilityResponse {
    private String userId;
    private MembershipTier eligibleTier;
    private int orderCount;
    private BigDecimal monthlyOrderValue;
}
