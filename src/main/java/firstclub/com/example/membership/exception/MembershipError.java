package firstclub.com.example.membership.exception;

import lombok.Getter;

@Getter
public enum MembershipError {
    PLAN_NOT_FOUND(60001, 404, "Plan not found"),
    MEMBERSHIP_ALREADY_ACTIVE(60002, 409, "User already has an active membership"),
    MEMBERSHIP_NOT_FOUND(60003, 404, "Membership not found"),
    INVALID_TIER_TRANSITION(60004, 400, "Invalid tier upgrade/downgrade"),
    CANCELLATION_NOT_ALLOWED(60005, 400, "Membership cannot be cancelled in current state"),
    DATABASE_ERROR(60006, 500, "Database operation failed"),
    WORKFLOW_ERROR(60007, 500, "Workflow start failed");

    private final int code;
    private final int httpStatus;
    private final String message;

    MembershipError(int code, int httpStatus, String message) {
        this.code = code;
        this.httpStatus = httpStatus;
        this.message = message;
    }
}
