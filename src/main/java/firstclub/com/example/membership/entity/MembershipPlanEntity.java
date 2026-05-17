package firstclub.com.example.membership.entity;

import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.PlanStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;

@Data
@Document(collection = "membership_plans")
public class MembershipPlanEntity {
    @Id
    private String planId;
    private String name;
    private MembershipTenure tenure;
    private int durationDays;
    private Map<MembershipTier, BigDecimal> priceByTier;
    private PlanStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
