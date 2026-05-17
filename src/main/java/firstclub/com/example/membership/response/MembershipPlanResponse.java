package firstclub.com.example.membership.response;

import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.PlanStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class MembershipPlanResponse {
    private String planId;
    private String name;
    private MembershipTenure tenure;
    private int durationDays;
    private Map<MembershipTier, BigDecimal> priceByTier;
    private PlanStatus status;
}
