package firstclub.com.example.membership.controller;

import firstclub.com.example.membership.request.CreatePlanRequest;
import firstclub.com.example.membership.response.MembershipPlanResponse;
import firstclub.com.example.membership.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/plans")
@RequiredArgsConstructor
public class MembershipPlanController {

    private final MembershipPlanService planService;

    @GetMapping
    public List<MembershipPlanResponse> getActivePlans() {
        return planService.getActivePlans();
    }

    @GetMapping("/{planId}")
    public MembershipPlanResponse getPlanById(@PathVariable String planId) {
        return planService.getPlanById(planId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MembershipPlanResponse createPlan(@RequestBody CreatePlanRequest request) {
        return planService.createPlan(request);
    }

    @PutMapping("/{planId}")
    public MembershipPlanResponse updatePlan(@PathVariable String planId,
                                             @RequestBody CreatePlanRequest request) {
        return planService.updatePlan(planId, request);
    }
}
