package firstclub.com.example.membership.service;

import firstclub.com.example.membership.request.CancelMembershipRequest;
import firstclub.com.example.membership.request.SubscribeRequest;
import firstclub.com.example.membership.request.TierChangeRequest;
import firstclub.com.example.membership.response.UserMembershipResponse;

import java.util.List;

public interface UserMembershipService {
    UserMembershipResponse subscribe(SubscribeRequest request);
    UserMembershipResponse upgradeTier(String membershipId, TierChangeRequest request);
    UserMembershipResponse downgradeTier(String membershipId, TierChangeRequest request);
    void cancelMembership(String membershipId, CancelMembershipRequest request);
    UserMembershipResponse getActiveMembership(String userId);
    List<UserMembershipResponse> getMembershipHistory(String userId);
}
