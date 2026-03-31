// ReadingSessionJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.ReadingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface ReadingSessionJPARepository extends JpaRepository<ReadingSessionEntity, Long> {

    List<ReadingSessionEntity> findByUserId(Long userId);

    // Count distinct books read this month — for subscription limit check
    @Query("SELECT COUNT(DISTINCT rs.book.id) FROM ReadingSessionEntity rs " +
            "WHERE rs.user.id = :userId AND rs.startedAt >= :startOfMonth")
    int countBooksReadThisMonth(@Param("userId") Long userId,
                                @Param("startOfMonth") LocalDateTime startOfMonth);

    boolean existsByUserIdAndBookId(Long userId, Long bookId);
}