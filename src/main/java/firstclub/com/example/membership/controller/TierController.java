package firstclub.com.example.membership.controller;

import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.request.CreateTierCriteriaRequest;
import firstclub.com.example.membership.request.UpdateBenefitRequest;
import firstclub.com.example.membership.response.TierBenefitResponse;
import firstclub.com.example.membership.response.TierEligibilityResponse;
import firstclub.com.example.membership.service.BenefitConfigService;
import firstclub.com.example.membership.service.TierEligibilityService;
import firstclub.com.example.membership.enums.TierCriteriaType;
import firstclub.com.example.membership.repository.TierCriteriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import firstclub.com.example.membership.strategy.UserTierContext;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/tiers")
@RequiredArgsConstructor
public class TierController {

    private final BenefitConfigService benefitConfigService;
    private final TierEligibilityService tierEligibilityService;
    private final TierCriteriaRepository tierCriteriaRepository;

    @GetMapping
    public List<TierBenefitResponse> getAllTierBenefits() {
        return benefitConfigService.getAllBenefits();
    }

    @GetMapping("/{tier}/benefits")
    public TierBenefitResponse getBenefitsForTier(@PathVariable MembershipTier tier) {
        return benefitConfigService.getBenefitsForTier(tier);
    }

    @PutMapping("/{tier}/benefits")
    public TierBenefitResponse updateBenefits(@PathVariable MembershipTier tier,
                                               @RequestBody UpdateBenefitRequest request) {
        return benefitConfigService.updateBenefits(tier, request);
    }

    @GetMapping("/criteria")
    public List<TierCriteriaEntity> getAllCriteria() {
        return tierCriteriaRepository.findAll();
    }

    @PostMapping("/criteria")
    @ResponseStatus(HttpStatus.CREATED)
    public TierCriteriaEntity createCriteria(@RequestBody CreateTierCriteriaRequest request) {
        TierCriteriaEntity entity = new TierCriteriaEntity();
        entity.setCriteriaId(UUID.randomUUID().toString());
        entity.setTier(request.getTier());
        entity.setCriteriaType(request.getCriteriaType());
        entity.setMinOrderCount(request.getMinOrderCount());
        entity.setMinOrderValue(request.getMinOrderValue());
        entity.setCohortIdentifier(request.getCohortIdentifier());
        entity.setActive(true);
        entity.setCreatedAt(Instant.now());
        return tierCriteriaRepository.save(entity);
    }

    @GetMapping("/users/{userId}/eligibility")
    public TierEligibilityResponse getUserEligibility(@PathVariable String userId) {
        UserTierContext ctx = tierEligibilityService.getUserTierContext(userId);
        MembershipTier eligibleTier = tierEligibilityService.evaluateEligibleTier(userId, ctx);

        TierEligibilityResponse response = new TierEligibilityResponse();
        response.setUserId(userId);
        response.setEligibleTier(eligibleTier);
        response.setOrderCount(ctx.getOrderCount());
        response.setMonthlyOrderValue(ctx.getMonthlyOrderValue());
        return response;
    }
}
