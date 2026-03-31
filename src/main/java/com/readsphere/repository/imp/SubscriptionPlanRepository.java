// SubscriptionPlanRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.SubscriptionPlanEntity;
import com.readsphere.enums.PlanType;
import com.readsphere.exception.PlanNotFoundException;
import com.readsphere.repository.jpa.SubscriptionPlanJPARepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class SubscriptionPlanRepository {

    private final SubscriptionPlanJPARepository subscriptionPlanJPARepository;

    public SubscriptionPlanRepository(SubscriptionPlanJPARepository subscriptionPlanJPARepository) {
        this.subscriptionPlanJPARepository = subscriptionPlanJPARepository;
    }

    public SubscriptionPlanEntity findByName(PlanType name) {
        return subscriptionPlanJPARepository.findByName(name)
                .orElseThrow(() -> new PlanNotFoundException("Plan not found: " + name));
    }

    public List<SubscriptionPlanEntity> findAll() {
        return subscriptionPlanJPARepository.findAll();
    }

    public SubscriptionPlanEntity save(SubscriptionPlanEntity plan) {
        return subscriptionPlanJPARepository.save(plan);
    }
}