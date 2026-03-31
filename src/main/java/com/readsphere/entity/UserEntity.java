package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Firebase UID — bridge between Firebase and our DB
    // Every token Firebase sends contains this UID
    @Column(name="firebase_uid",nullable = false, unique = true)
    private String firebaseUid;

    // Pulled from Firebase profile on first login
    @Column(name="full_name",nullable = false)
    private String fullName;

    // Unique email — one person = one account
    @Column(name="email",nullable = false, unique = true)
    private String email;

    // Optional — set by user in profile settings
    @Column(name = "dob")
    private LocalDate dob;

    // Set automatically when user first registers
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Which subscription plan this user is on
    // NULL means FREE tier
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plan_id")
    private SubscriptionPlanEntity plan;
}