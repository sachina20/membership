package firstclub.com.example.membership.service;

import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.request.UpdateBenefitRequest;
import firstclub.com.example.membership.response.TierBenefitResponse;

import java.util.List;

public interface BenefitConfigService {
    List<TierBenefitResponse> getAllBenefits();
    TierBenefitResponse getBenefitsForTier(MembershipTier tier);
    TierBenefitResponse updateBenefits(MembershipTier tier, UpdateBenefitRequest request);
}
