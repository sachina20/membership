package firstclub.com.example.membership.service.impl;

import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.TierCriteriaType;
import firstclub.com.example.membership.repository.TierCriteriaRepository;
import firstclub.com.example.membership.repository.UserOrderStatsRepository;
import firstclub.com.example.membership.service.TierEligibilityService;
import firstclub.com.example.membership.strategy.TierEligibilityStrategy;
import firstclub.com.example.membership.strategy.UserTierContext;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TierEligibilityServiceImpl implements TierEligibilityService {

    private final Map<TierCriteriaType, TierEligibilityStrategy> strategies;
    private final TierCriteriaRepository criteriaRepository;
    private final UserOrderStatsRepository orderStatsRepository;

    public TierEligibilityServiceImpl(List<TierEligibilityStrategy> strategyList,
                                      TierCriteriaRepository criteriaRepository,
                                      UserOrderStatsRepository orderStatsRepository) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(TierEligibilityStrategy::supports, s -> s));
        this.criteriaRepository = criteriaRepository;
        this.orderStatsRepository = orderStatsRepository;
    }

    @Override
    public MembershipTier evaluateEligibleTier(String userId, UserTierContext ctx) {
        List<TierCriteriaEntity> allActiveCriteria = criteriaRepository.findByActive(true);

        return strategies.values().stream()
                .map(strategy -> {
                    List<TierCriteriaEntity> relevant = allActiveCriteria.stream()
                            .filter(c -> c.getCriteriaType() == strategy.supports())
                            .collect(Collectors.toList());
                    return strategy.evaluate(ctx, relevant);
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .max(Comparator.comparingInt(MembershipTier::getRank))
                .orElse(MembershipTier.SILVER);
    }

    @Override
    public UserTierContext getUserTierContext(String userId) {
        return orderStatsRepository.findByUserId(userId)
                .map(stats -> UserTierContext.builder()
                        .userId(userId)
                        .orderCount(stats.getOrderCount())
                        .monthlyOrderValue(stats.getMonthlyOrderValue())
                        .cohortIds(stats.getCohortIds() != null ? stats.getCohortIds() : Collections.emptyList())
                        .build())
                .orElse(UserTierContext.builder()
                        .userId(userId)
                        .orderCount(0)
                        .monthlyOrderValue(BigDecimal.ZERO)
                        .cohortIds(Collections.emptyList())
                        .build());
    }
}
