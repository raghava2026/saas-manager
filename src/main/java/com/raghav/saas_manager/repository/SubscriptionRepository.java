package com.raghav.saas_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.raghav.saas_manager.entity.Subscription;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    // Get all subscriptions for a specific user
    List<Subscription> findByUserId(Long userId);

    // Get subscriptions expiring before a certain date (for renewal alerts)
    List<Subscription> findByRenewalDateBefore(LocalDate date);
}