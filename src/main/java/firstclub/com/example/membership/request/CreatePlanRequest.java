package firstclub.com.example.membership.request;

import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.PlanStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Map;

@Data
@NoArgsConstructor
public class CreatePlanRequest {
    private String name;
    private MembershipTenure tenure;
    private Map<MembershipTier, BigDecimal> priceByTier;
    private PlanStatus status;
}
