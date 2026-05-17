package firstclub.com.example.membership.request;

import firstclub.com.example.membership.enums.MembershipTier;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscribeRequest {
    private String userId;
    private String planId;
    private MembershipTier tier;
}
