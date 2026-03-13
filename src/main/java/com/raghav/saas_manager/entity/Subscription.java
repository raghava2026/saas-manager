package com.raghav.saas_manager.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;         // e.g. Slack, Zoom

    @Column(nullable = false)
    private Double cost;         // e.g. 50.00

    @Column(name = "renewal_date", nullable = false)
    private LocalDate renewalDate;  // when it renews

    @Column(nullable = false)
    private String owner;        // who owns this subscription

    private String status;       // ACTIVE / INACTIVE

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;           // which user added this

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}