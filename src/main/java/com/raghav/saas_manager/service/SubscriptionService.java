package com.raghav.saas_manager.service;

import com.raghav.saas_manager.entity.Subscription;
import com.raghav.saas_manager.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    // Get all subscriptions for a user
    public List<Subscription> getAllSubscriptions(Long userId) {
        return subscriptionRepository.findByUserId(userId);
    }

    // Add new subscription
    public Subscription addSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    // Update subscription
    public Subscription updateSubscription(Long id, Subscription updatedData) {
        Subscription existing = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        existing.setName(updatedData.getName());
        existing.setCost(updatedData.getCost());
        existing.setRenewalDate(updatedData.getRenewalDate());
        existing.setOwner(updatedData.getOwner());
        existing.setStatus(updatedData.getStatus());

        return subscriptionRepository.save(existing);
    }

    // Delete subscription
    public void deleteSubscription(Long id) {
        subscriptionRepository.deleteById(id);
    }

    // Get subscriptions expiring in next 30 days (Renewal Alert)
    public List<Subscription> getExpiringSoon() {
        LocalDate today = LocalDate.now();
        LocalDate next30Days = today.plusDays(30);
        return subscriptionRepository.findByRenewalDateBefore(next30Days);
    }
}