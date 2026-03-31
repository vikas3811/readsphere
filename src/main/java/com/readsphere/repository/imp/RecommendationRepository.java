// RecommendationRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.RecommendationEntity;
import com.readsphere.repository.jpa.RecommendationJPARepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public class RecommendationRepository {

    private final RecommendationJPARepository recommendationJPARepository;

    public RecommendationRepository(RecommendationJPARepository recommendationJPARepository) {
        this.recommendationJPARepository = recommendationJPARepository;
    }

    public List<RecommendationEntity> findByUserIdSorted(Long userId) {
        return recommendationJPARepository.findByUserIdOrderByScoreDesc(userId);
    }

    @Transactional
    public void deleteByUserId(Long userId) {
        recommendationJPARepository.deleteByUserId(userId);
    }

    public void saveAll(List<RecommendationEntity> recommendations) {
        recommendationJPARepository.saveAll(recommendations);
    }
}