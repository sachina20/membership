package firstclub.com.example.membership.response;

import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TierBenefitResponse {
    private MembershipTier tier;
    private boolean freeDelivery;
    private BigDecimal discountPercentage;
    private boolean exclusiveDeals;
    private boolean prioritySupport;
    private BigDecimal maxDiscountCap;
}
