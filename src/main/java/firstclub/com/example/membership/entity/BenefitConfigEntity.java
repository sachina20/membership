package firstclub.com.example.membership.entity;

import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Document(collection = "benefit_configs")
public class BenefitConfigEntity {
    @Id
    private String benefitId;
    private MembershipTier tier;
    private boolean freeDelivery;
    private BigDecimal discountPercentage;
    private boolean exclusiveDeals;
    private boolean prioritySupport;
    private BigDecimal maxDiscountCap;
    private Instant createdAt;
    private Instant updatedAt;
}
