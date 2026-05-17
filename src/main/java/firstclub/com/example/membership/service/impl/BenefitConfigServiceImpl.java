package firstclub.com.example.membership.service.impl;

import firstclub.com.example.membership.adaptor.MembershipAdaptor;
import firstclub.com.example.membership.entity.BenefitConfigEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.exception.MembershipError;
import firstclub.com.example.membership.exception.MembershipException;
import firstclub.com.example.membership.repository.BenefitConfigRepository;
import firstclub.com.example.membership.request.UpdateBenefitRequest;
import firstclub.com.example.membership.response.TierBenefitResponse;
import firstclub.com.example.membership.service.BenefitConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BenefitConfigServiceImpl implements BenefitConfigService {

    private final BenefitConfigRepository benefitConfigRepository;

    @Override
    public List<TierBenefitResponse> getAllBenefits() {
        return benefitConfigRepository.findAll().stream()
                .map(MembershipAdaptor::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TierBenefitResponse getBenefitsForTier(MembershipTier tier) {
        return benefitConfigRepository.findByTier(tier)
                .map(MembershipAdaptor::toResponse)
                .orElseThrow(() -> new MembershipException(MembershipError.PLAN_NOT_FOUND,
                        "No benefit config found for tier: " + tier));
    }

    @Override
    public TierBenefitResponse updateBenefits(MembershipTier tier, UpdateBenefitRequest request) {
        BenefitConfigEntity entity = benefitConfigRepository.findByTier(tier)
                .orElseThrow(() -> new MembershipException(MembershipError.PLAN_NOT_FOUND,
                        "No benefit config found for tier: " + tier));
        entity.setFreeDelivery(request.isFreeDelivery());
        entity.setDiscountPercentage(request.getDiscountPercentage());
        entity.setExclusiveDeals(request.isExclusiveDeals());
        entity.setPrioritySupport(request.isPrioritySupport());
        entity.setMaxDiscountCap(request.getMaxDiscountCap());
        entity.setUpdatedAt(Instant.now());
        return MembershipAdaptor.toResponse(benefitConfigRepository.save(entity));
    }
}
