// SubscriptionController.java
package com.readsphere.controller;

import com.readsphere.entity.*;
import com.readsphere.enums.PlanType;
import com.readsphere.service.SubscriptionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping("/plans")
    public ResponseEntity<List<SubscriptionPlanEntity>> getAllPlans() {
        return ResponseEntity.ok(subscriptionService.getAllPlans());
    }

    @PostMapping("/subscribe")
    public ResponseEntity<UserEntity> subscribe(@RequestBody Map<String, String> body,
                                                HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        PlanType planType = PlanType.valueOf(body.get("plan"));
        return ResponseEntity.ok(subscriptionService.subscribe(user, planType));
    }

    @GetMapping("/my-plan")
    public ResponseEntity<SubscriptionPlanEntity> getMyPlan(HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(subscriptionService.getCurrentPlan(user));
    }
}