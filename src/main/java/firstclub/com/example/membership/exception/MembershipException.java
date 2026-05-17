package firstclub.com.example.membership.exception;

import lombok.Getter;

@Getter
public class MembershipException extends RuntimeException {
    private final MembershipError error;

    public MembershipException(MembershipError error) {
        super(error.getMessage());
        this.error = error;
    }

    public MembershipException(MembershipError error, String detail) {
        super(detail);
        this.error = error;
    }
}
