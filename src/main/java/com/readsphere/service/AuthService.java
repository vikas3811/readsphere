// AuthService.java
package com.readsphere.service;

import com.readsphere.entity.*;
import com.readsphere.enums.PlanType;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final SubscriptionPlanRepository subscriptionPlanRepository;

    public AuthService(UserRepository userRepository,
                       SubscriptionPlanRepository subscriptionPlanRepository) {
        this.userRepository = userRepository;
        this.subscriptionPlanRepository = subscriptionPlanRepository;
    }

    // Called once on first Firebase login — POST /auth/sync
    public UserEntity syncUser(String firebaseUid, String email, String fullName) {
        if (userRepository.existsByFirebaseUid(firebaseUid)) {
            return userRepository.findByFirebaseUid(firebaseUid);
        }

        // First login — assign FREE plan, create user
        SubscriptionPlanEntity freePlan = subscriptionPlanRepository.findByName(PlanType.FREE);

        UserEntity newUser = UserEntity.builder()
                .firebaseUid(firebaseUid)
                .email(email)
                .fullName(fullName)
                .plan(freePlan)
                .build();

        return userRepository.save(newUser);
    }

    // Used by filter — resolve Firebase UID to UserEntity
    public UserEntity getUserFromFirebaseUid(String firebaseUid) {
        return userRepository.findByFirebaseUid(firebaseUid);
    }
}