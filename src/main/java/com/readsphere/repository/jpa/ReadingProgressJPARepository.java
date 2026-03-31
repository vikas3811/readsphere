// ReadingProgressJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.ReadingProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReadingProgressJPARepository extends JpaRepository<ReadingProgressEntity, Long> {
    Optional<ReadingProgressEntity> findByUserIdAndBookId(Long userId, Long bookId);
    // Recently read — sorted by last opened
    List<ReadingProgressEntity> findByUserIdOrderByLastReadAtDesc(Long userId);
    List<ReadingProgressEntity> findByUserIdAndIsBookmarkedTrue(Long userId);
}