// SubscriptionService.java
package com.readsphere.service;

import com.readsphere.entity.*;
import com.readsphere.enums.PlanType;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final UserRepository userRepository;

    public SubscriptionService(SubscriptionPlanRepository subscriptionPlanRepository,
                               UserRepository userRepository) {
        this.subscriptionPlanRepository = subscriptionPlanRepository;
        this.userRepository = userRepository;
    }

    public List<SubscriptionPlanEntity> getAllPlans() {
        return subscriptionPlanRepository.findAll();
    }

    public UserEntity subscribe(UserEntity user, PlanType planType) {
        SubscriptionPlanEntity plan = subscriptionPlanRepository.findByName(planType);
        user.setPlan(plan);
        return userRepository.save(user);
    }

    public SubscriptionPlanEntity getCurrentPlan(UserEntity user) {
        return user.getPlan();
    }
}