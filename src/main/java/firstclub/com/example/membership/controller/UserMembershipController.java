package firstclub.com.example.membership.controller;

import firstclub.com.example.membership.request.CancelMembershipRequest;
import firstclub.com.example.membership.request.SubscribeRequest;
import firstclub.com.example.membership.request.TierChangeRequest;
import firstclub.com.example.membership.response.UserMembershipResponse;
import firstclub.com.example.membership.service.UserMembershipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/membership")
@RequiredArgsConstructor
public class UserMembershipController {

    private final UserMembershipService membershipService;

    @PostMapping("/subscribe")
    @ResponseStatus(HttpStatus.CREATED)
    public UserMembershipResponse subscribe(@RequestBody SubscribeRequest request) {
        return membershipService.subscribe(request);
    }

    @PostMapping("/{membershipId}/upgrade")
    public UserMembershipResponse upgrade(@PathVariable String membershipId,
                                          @RequestBody TierChangeRequest request) {
        return membershipService.upgradeTier(membershipId, request);
    }

    @PostMapping("/{membershipId}/downgrade")
    public UserMembershipResponse downgrade(@PathVariable String membershipId,
                                            @RequestBody TierChangeRequest request) {
        return membershipService.downgradeTier(membershipId, request);
    }

    @PostMapping("/{membershipId}/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable String membershipId,
                       @RequestBody CancelMembershipRequest request) {
        membershipService.cancelMembership(membershipId, request);
    }

    @GetMapping("/users/{userId}")
    public UserMembershipResponse getActiveMembership(@PathVariable String userId) {
        return membershipService.getActiveMembership(userId);
    }

    @GetMapping("/users/{userId}/history")
    public List<UserMembershipResponse> getMembershipHistory(@PathVariable String userId) {
        return membershipService.getMembershipHistory(userId);
    }
}
