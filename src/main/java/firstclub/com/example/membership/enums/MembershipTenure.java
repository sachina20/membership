package firstclub.com.example.membership.enums;

public enum MembershipTenure {
    MONTHLY(30), QUARTERLY(90), YEARLY(365);

    private final int durationDays;

    MembershipTenure(int durationDays) {
        this.durationDays = durationDays;
    }

    public int getDurationDays() {
        return durationDays;
    }
}
