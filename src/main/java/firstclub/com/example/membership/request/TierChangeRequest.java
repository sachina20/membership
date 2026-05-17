package firstclub.com.example.membership.request;

import firstclub.com.example.membership.enums.MembershipTier;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TierChangeRequest {
    private MembershipTier targetTier;
}
