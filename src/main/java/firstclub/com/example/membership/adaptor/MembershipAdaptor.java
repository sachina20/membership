package firstclub.com.example.membership.adaptor;

import firstclub.com.example.membership.entity.BenefitConfigEntity;
import firstclub.com.example.membership.entity.MembershipPlanEntity;
import firstclub.com.example.membership.entity.UserMembershipEntity;
import firstclub.com.example.membership.response.MembershipPlanResponse;
import firstclub.com.example.membership.response.TierBenefitResponse;
import firstclub.com.example.membership.response.UserMembershipResponse;

public class MembershipAdaptor {

    private MembershipAdaptor() {}

    public static MembershipPlanResponse toResponse(MembershipPlanEntity entity) {
        MembershipPlanResponse response = new MembershipPlanResponse();
        response.setPlanId(entity.getPlanId());
        response.setName(entity.getName());
        response.setTenure(entity.getTenure());
        response.setDurationDays(entity.getDurationDays());
        response.setPriceByTier(entity.getPriceByTier());
        response.setStatus(entity.getStatus());
        return response;
    }

    public static UserMembershipResponse toResponse(UserMembershipEntity entity) {
        UserMembershipResponse response = new UserMembershipResponse();
        response.setMembershipId(entity.getMembershipId());
        response.setUserId(entity.getUserId());
        response.setPlanId(entity.getPlanId());
        response.setTier(entity.getTier());
        response.setTenure(entity.getTenure());
        response.setStatus(entity.getStatus());
        response.setStartDate(entity.getStartDate());
        response.setExpiryDate(entity.getExpiryDate());
        response.setAutoRenew(entity.isAutoRenew());
        return response;
    }

    public static TierBenefitResponse toResponse(BenefitConfigEntity entity) {
        TierBenefitResponse response = new TierBenefitResponse();
        response.setTier(entity.getTier());
        response.setFreeDelivery(entity.isFreeDelivery());
        response.setDiscountPercentage(entity.getDiscountPercentage());
        response.setExclusiveDeals(entity.isExclusiveDeals());
        response.setPrioritySupport(entity.isPrioritySupport());
        response.setMaxDiscountCap(entity.getMaxDiscountCap());
        return response;
    }
}
