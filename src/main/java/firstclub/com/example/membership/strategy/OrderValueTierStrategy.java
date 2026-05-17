package firstclub.com.example.membership.strategy;

import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.TierCriteriaType;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class OrderValueTierStrategy implements TierEligibilityStrategy {

    @Override
    public Optional<MembershipTier> evaluate(UserTierContext ctx, List<TierCriteriaEntity> criteria) {
        return criteria.stream()
                .filter(c -> c.getMinOrderValue() != null
                        && ctx.getMonthlyOrderValue() != null
                        && ctx.getMonthlyOrderValue().compareTo(c.getMinOrderValue()) >= 0)
                .max(Comparator.comparingInt(c -> c.getTier().getRank()))
                .map(TierCriteriaEntity::getTier);
    }

    @Override
    public TierCriteriaType supports() {
        return TierCriteriaType.ORDER_VALUE;
    }
}
