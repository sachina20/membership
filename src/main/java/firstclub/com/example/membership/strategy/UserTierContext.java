package firstclub.com.example.membership.strategy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserTierContext {
    private String userId;
    private int orderCount;
    private BigDecimal monthlyOrderValue;
    private List<String> cohortIds;
}
