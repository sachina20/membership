package firstclub.com.example.membership.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CancelMembershipRequest {
    private String reason;
}
