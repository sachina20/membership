package firstclub.com.example.membership.request;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class UpdateBenefitRequest {
    private boolean freeDelivery;
    private BigDecimal discountPercentage;
    private boolean exclusiveDeals;
    private boolean prioritySupport;
    private BigDecimal maxDiscountCap;
}
