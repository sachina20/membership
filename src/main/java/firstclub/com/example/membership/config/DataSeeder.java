package firstclub.com.example.membership.config;

import firstclub.com.example.membership.entity.BenefitConfigEntity;
import firstclub.com.example.membership.entity.MembershipPlanEntity;
import firstclub.com.example.membership.entity.TierCriteriaEntity;
import firstclub.com.example.membership.entity.UserOrderStatsEntity;
import firstclub.com.example.membership.enums.MembershipTenure;
import firstclub.com.example.membership.enums.MembershipTier;
import firstclub.com.example.membership.enums.PlanStatus;
import firstclub.com.example.membership.enums.TierCriteriaType;
import firstclub.com.example.membership.repository.BenefitConfigRepository;
import firstclub.com.example.membership.repository.MembershipPlanRepository;
import firstclub.com.example.membership.repository.TierCriteriaRepository;
import firstclub.com.example.membership.repository.UserOrderStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@Order(1)
@RequiredArgsConstructor
public class DataSeeder implements ApplicationRunner {

    private final MembershipPlanRepository planRepository;
    private final BenefitConfigRepository benefitConfigRepository;
    private final TierCriteriaRepository tierCriteriaRepository;
    private final UserOrderStatsRepository orderStatsRepository;

    @Override
    public void run(ApplicationArguments args) {
        seedPlans();
        seedBenefits();
        seedCriteria();
        seedOrderStats();
    }

    private void seedPlans() {
        if (planRepository.count() > 0) return;

        planRepository.saveAll(List.of(
                buildPlan("Monthly", MembershipTenure.MONTHLY,
                        Map.of(MembershipTier.SILVER, new BigDecimal("49"),
                                MembershipTier.GOLD, new BigDecimal("99"),
                                MembershipTier.PLATINUM, new BigDecimal("199"))),
                buildPlan("Quarterly", MembershipTenure.QUARTERLY,
                        Map.of(MembershipTier.SILVER, new BigDecimal("129"),
                                MembershipTier.GOLD, new BigDecimal("249"),
                                MembershipTier.PLATINUM, new BigDecimal("549"))),
                buildPlan("Yearly", MembershipTenure.YEARLY,
                        Map.of(MembershipTier.SILVER, new BigDecimal("449"),
                                MembershipTier.GOLD, new BigDecimal("899"),
                                MembershipTier.PLATINUM, new BigDecimal("1999")))
        ));
    }

    private MembershipPlanEntity buildPlan(String name, MembershipTenure tenure,
                                           Map<MembershipTier, BigDecimal> prices) {
        MembershipPlanEntity plan = new MembershipPlanEntity();
        plan.setPlanId(UUID.randomUUID().toString());
        plan.setName(name);
        plan.setTenure(tenure);
        plan.setDurationDays(tenure.getDurationDays());
        plan.setPriceByTier(prices);
        plan.setStatus(PlanStatus.ACTIVE);
        plan.setCreatedAt(Instant.now());
        plan.setUpdatedAt(Instant.now());
        return plan;
    }

    private void seedBenefits() {
        if (benefitConfigRepository.count() > 0) return;

        benefitConfigRepository.saveAll(List.of(
                buildBenefit(MembershipTier.SILVER, false, new BigDecimal("5"), false, false, new BigDecimal("100")),
                buildBenefit(MembershipTier.GOLD, true, new BigDecimal("10"), true, false, new BigDecimal("500")),
                buildBenefit(MembershipTier.PLATINUM, true, new BigDecimal("20"), true, true, new BigDecimal("2000"))
        ));
    }

    private BenefitConfigEntity buildBenefit(MembershipTier tier, boolean freeDelivery,
                                             BigDecimal discount, boolean exclusiveDeals,
                                             boolean prioritySupport, BigDecimal cap) {
        BenefitConfigEntity entity = new BenefitConfigEntity();
        entity.setBenefitId(UUID.randomUUID().toString());
        entity.setTier(tier);
        entity.setFreeDelivery(freeDelivery);
        entity.setDiscountPercentage(discount);
        entity.setExclusiveDeals(exclusiveDeals);
        entity.setPrioritySupport(prioritySupport);
        entity.setMaxDiscountCap(cap);
        entity.setCreatedAt(Instant.now());
        entity.setUpdatedAt(Instant.now());
        return entity;
    }

    private void seedCriteria() {
        if (tierCriteriaRepository.count() > 0) return;

        tierCriteriaRepository.saveAll(List.of(
                buildOrderCountCriteria(MembershipTier.SILVER, 1),
                buildOrderValueCriteria(MembershipTier.SILVER, new BigDecimal("500")),
                buildOrderCountCriteria(MembershipTier.GOLD, 5),
                buildOrderValueCriteria(MembershipTier.GOLD, new BigDecimal("2000")),
                buildOrderCountCriteria(MembershipTier.PLATINUM, 10),
                buildOrderValueCriteria(MembershipTier.PLATINUM, new BigDecimal("5000"))
        ));
    }

    private TierCriteriaEntity buildOrderCountCriteria(MembershipTier tier, int minCount) {
        TierCriteriaEntity entity = new TierCriteriaEntity();
        entity.setCriteriaId(UUID.randomUUID().toString());
        entity.setTier(tier);
        entity.setCriteriaType(TierCriteriaType.ORDER_COUNT);
        entity.setMinOrderCount(minCount);
        entity.setActive(true);
        entity.setCreatedAt(Instant.now());
        return entity;
    }

    private TierCriteriaEntity buildOrderValueCriteria(MembershipTier tier, BigDecimal minValue) {
        TierCriteriaEntity entity = new TierCriteriaEntity();
        entity.setCriteriaId(UUID.randomUUID().toString());
        entity.setTier(tier);
        entity.setCriteriaType(TierCriteriaType.ORDER_VALUE);
        entity.setMinOrderValue(minValue);
        entity.setActive(true);
        entity.setCreatedAt(Instant.now());
        return entity;
    }

    private void seedOrderStats() {
        if (orderStatsRepository.count() > 0) return;

        orderStatsRepository.saveAll(List.of(
                buildOrderStats("user1", 1, new BigDecimal("400"), List.of()),          // qualifies: SILVER (count)
                buildOrderStats("user2", 6, new BigDecimal("2500"), List.of()),          // qualifies: GOLD  (count + value)
                buildOrderStats("user3", 12, new BigDecimal("6000"), List.of("VIP")),    // qualifies: PLATINUM
                buildOrderStats("user123", 7, new BigDecimal("3000"), List.of("EARLY_ADOPTER")) // GOLD
        ));
    }

    private UserOrderStatsEntity buildOrderStats(String userId, int orderCount,
                                                 BigDecimal monthlyOrderValue, List<String> cohortIds) {
        UserOrderStatsEntity entity = new UserOrderStatsEntity();
        entity.setId(UUID.randomUUID().toString());
        entity.setUserId(userId);
        entity.setOrderCount(orderCount);
        entity.setMonthlyOrderValue(monthlyOrderValue);
        entity.setCohortIds(cohortIds);
        entity.setUpdatedAt(Instant.now());
        return entity;
    }
}
