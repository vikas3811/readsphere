package com.readsphere.entity;

import com.readsphere.enums.PlanType;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity
@Table(name = "subscription_plans")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class SubscriptionPlanEntity {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // Stored as STRING in DB — "FREE", "BASIC" etc.
        // EnumType.STRING means DB stores "FREE" not 0, 1, 2
        // EnumType.ORDINAL would store 0,1,2 — avoid this
        // because adding a new enum value would shift all numbers
        @Enumerated(EnumType.STRING)
        @Column(nullable = false, unique = true)
        private PlanType name;

        // Monthly price
        @Column(nullable = false)
        private BigDecimal price;

        // -1 means unlimited (PRO and PREMIUM)
        @Column(name = "books_per_month", nullable = false)
        private int booksPerMonth;

        // Only PRO and PREMIUM can download
        @Column(name = "can_download", nullable = false)
        private boolean canDownload;

        // % off on physical book purchase
        @Column(name = "discount_percent", nullable = false)
        private int discountPercent;

        // Marketing text shown on plans page
        private String description;


}
