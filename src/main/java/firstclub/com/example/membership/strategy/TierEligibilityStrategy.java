package firstclub.com.example.membership.strategy;

import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.TierCriteriaType;

import java.util.List;
import java.util.Optional;

public interface TierEligibilityStrategy {
    Optional<MembershipTier> evaluate(UserTierContext ctx, List<TierCriteriaEntity> criteria);
    TierCriteriaType supports();
}
