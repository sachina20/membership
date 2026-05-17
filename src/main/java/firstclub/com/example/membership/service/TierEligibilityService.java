package firstclub.com.example.membership.service;

import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.strategy.UserTierContext;

public interface TierEligibilityService {
    MembershipTier evaluateEligibleTier(String userId, UserTierContext ctx);
    UserTierContext getUserTierContext(String userId);
}
