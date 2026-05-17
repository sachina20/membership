package firstclub.com.example.membership.response;

import firstclub.com.example.membership.enums.MembershipStatus;
import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;

import java.time.Instant;

@Data
public class UserMembershipResponse {
    private String membershipId;
    private String userId;
    private String planId;
    private MembershipTier tier;
    private MembershipTenure tenure;
    private MembershipStatus status;
    private Instant startDate;
    private Instant expiryDate;
    private boolean autoRenew;
}
