package firstclub.com.example.membership.activity;

import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.request.SubscribeRequest;
import firstclub.com.example.membership.strategy.UserTierContext;
import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface MembershipActivity {
    String createMembership(SubscribeRequest request);
    String processPayment(String membershipId);
    void activateMembership(String membershipId);
    void expireMembership(String membershipId);
    MembershipStatus getMembershipStatus(String membershipId);
    UserTierContext buildUserTierContext(String userId);
    MembershipTier evaluateTier(String userId, UserTierContext ctx);
    void updateMembershipTier(String membershipId, MembershipTier newTier);
    void startExpiryWorkflow(String membershipId);
    void startTierEvaluationWorkflow(String membershipId, String userId);
}
