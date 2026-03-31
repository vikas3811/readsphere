// RecommendationController.java
package com.readsphere.controller;

import com.readsphere.entity.*;
import com.readsphere.service.RecommendationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping
    public ResponseEntity<List<RecommendationEntity>> getRecommendations(HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(recommendationService.getRecommendations(user));
    }

    @PostMapping("/refresh")
    public ResponseEntity<List<RecommendationEntity>> refresh(HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(recommendationService.refreshRecommendations(user));
    }
}