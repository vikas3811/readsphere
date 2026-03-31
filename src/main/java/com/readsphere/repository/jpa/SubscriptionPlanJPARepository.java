package com.readsphere.repository.jpa;

import com.readsphere.entity.SubscriptionPlanEntity;
import com.readsphere.enums.PlanType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SubscriptionPlanJPARepository extends JpaRepository<SubscriptionPlanEntity, Long> {
    Optional<SubscriptionPlanEntity> findByName(PlanType name);
    boolean existsByName(PlanType name);
}