package com.raghav.saas_manager.controller;

import com.raghav.saas_manager.entity.Subscription;
import com.raghav.saas_manager.entity.User;
import com.raghav.saas_manager.repository.UserRepository;
import com.raghav.saas_manager.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private UserRepository userRepository;

    // Helper method to get logged in user
    private User getLoggedInUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));
    }

    // GET /subscriptions
    @GetMapping
    public ResponseEntity<List<Subscription>> getAll() {
        User user = getLoggedInUser();
        return ResponseEntity.ok(
            subscriptionService.getAllSubscriptions(user.getId()));
    }

    // POST /subscriptions
    @PostMapping
    public ResponseEntity<Subscription> add(
            @RequestBody Subscription subscription) {
        User user = getLoggedInUser();
        subscription.setUser(user);
        return ResponseEntity.ok(
            subscriptionService.addSubscription(subscription));
    }

    // PUT /subscriptions/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Subscription> update(
            @PathVariable Long id,
            @RequestBody Subscription subscription) {
        return ResponseEntity.ok(
            subscriptionService.updateSubscription(id, subscription));
    }

    // DELETE /subscriptions/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        subscriptionService.deleteSubscription(id);
        return ResponseEntity.ok("Subscription deleted successfully!");
    }

    // GET /subscriptions/expiring-soon
    @GetMapping("/expiring-soon")
    public ResponseEntity<List<Subscription>> getExpiringSoon() {
        return ResponseEntity.ok(subscriptionService.getExpiringSoon());
    }
}
