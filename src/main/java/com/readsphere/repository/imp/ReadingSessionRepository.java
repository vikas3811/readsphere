// ReadingSessionRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.ReadingSessionEntity;
import com.readsphere.exception.SessionNotFoundException;
import com.readsphere.repository.jpa.ReadingSessionJPARepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ReadingSessionRepository {

    private final ReadingSessionJPARepository readingSessionJPARepository;

    public ReadingSessionRepository(ReadingSessionJPARepository readingSessionJPARepository) {
        this.readingSessionJPARepository = readingSessionJPARepository;
    }

    public ReadingSessionEntity save(ReadingSessionEntity session) {
        return readingSessionJPARepository.save(session);
    }

    public ReadingSessionEntity findById(Long id) {
        return readingSessionJPARepository.findById(id)
                .orElseThrow(() -> new SessionNotFoundException(
                        "Session not found with ID: " + id));
    }

    public List<ReadingSessionEntity> findByUserId(Long userId) {
        return readingSessionJPARepository.findByUserId(userId);
    }

    public int countBooksReadThisMonth(Long userId, LocalDateTime startOfMonth) {
        return readingSessionJPARepository.countBooksReadThisMonth(userId, startOfMonth);
    }
}