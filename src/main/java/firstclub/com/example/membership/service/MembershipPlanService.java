package firstclub.com.example.membership.service;

import firstclub.com.example.membership.request.CreatePlanRequest;
import firstclub.com.example.membership.response.MembershipPlanResponse;

import java.util.List;

public interface MembershipPlanService {
    List<MembershipPlanResponse> getActivePlans();
    MembershipPlanResponse getPlanById(String planId);
    MembershipPlanResponse createPlan(CreatePlanRequest request);
    MembershipPlanResponse updatePlan(String planId, CreatePlanRequest request);
}
