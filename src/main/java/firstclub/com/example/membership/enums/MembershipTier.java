package firstclub.com.example.membership.enums;

import lombok.Getter;

@Getter
public enum MembershipTier {
    SILVER(1), GOLD(2), PLATINUM(3);

    private final int rank;

    MembershipTier(int rank) {
        this.rank = rank;
    }

}
