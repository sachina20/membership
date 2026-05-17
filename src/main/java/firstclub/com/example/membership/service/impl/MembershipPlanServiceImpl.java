package firstclub.com.example.membership.service.impl;

import firstclub.com.example.membership.adaptor.MembershipAdaptor;
import firstclub.com.example.membership.entity.MembershipPlanEntity;
import firstclub.com.example.membership.enums.PlanStatus;
import firstclub.com.example.membership.exception.MembershipError;
import firstclub.com.example.membership.exception.MembershipException;
import firstclub.com.example.membership.repository.MembershipPlanRepository;
import firstclub.com.example.membership.request.CreatePlanRequest;
import firstclub.com.example.membership.response.MembershipPlanResponse;
import firstclub.com.example.membership.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MembershipPlanServiceImpl implements MembershipPlanService {

    private final MembershipPlanRepository planRepository;

    @Override
    public List<MembershipPlanResponse> getActivePlans() {
        return planRepository.findByStatus(PlanStatus.ACTIVE).stream()
                .map(MembershipAdaptor::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MembershipPlanResponse getPlanById(String planId) {
        return planRepository.findById(planId)
                .map(MembershipAdaptor::toResponse)
                .orElseThrow(() -> new MembershipException(MembershipError.PLAN_NOT_FOUND));
    }

    @Override
    public MembershipPlanResponse createPlan(CreatePlanRequest request) {
        MembershipPlanEntity entity = new MembershipPlanEntity();
        entity.setPlanId(UUID.randomUUID().toString());
        entity.setName(request.getName());
        entity.setTenure(request.getTenure());
        entity.setDurationDays(request.getTenure().getDurationDays());
        entity.setPriceByTier(request.getPriceByTier());
        entity.setStatus(request.getStatus() != null ? request.getStatus() : PlanStatus.ACTIVE);
        entity.setCreatedAt(Instant.now());
        entity.setUpdatedAt(Instant.now());
        return MembershipAdaptor.toResponse(planRepository.save(entity));
    }

    @Override
    public MembershipPlanResponse updatePlan(String planId, CreatePlanRequest request) {
        MembershipPlanEntity entity = planRepository.findById(planId)
                .orElseThrow(() -> new MembershipException(MembershipError.PLAN_NOT_FOUND));
        if (request.getName() != null) entity.setName(request.getName());
        if (request.getPriceByTier() != null) entity.setPriceByTier(request.getPriceByTier());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        entity.setUpdatedAt(Instant.now());
        return MembershipAdaptor.toResponse(planRepository.save(entity));
    }
}
