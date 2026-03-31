// RecommendationJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.RecommendationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecommendationJPARepository extends JpaRepository<RecommendationEntity, Long> {
    // Sorted — highest score first
    List<RecommendationEntity> findByUserIdOrderByScoreDesc(Long userId);
    void deleteByUserId(Long userId);
}