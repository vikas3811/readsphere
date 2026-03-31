// ReadingProgressRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.ReadingProgressEntity;
import com.readsphere.repository.jpa.ReadingProgressJPARepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ReadingProgressRepository {

    private final ReadingProgressJPARepository readingProgressJPARepository;

    public ReadingProgressRepository(ReadingProgressJPARepository readingProgressJPARepository) {
        this.readingProgressJPARepository = readingProgressJPARepository;
    }

    public ReadingProgressEntity save(ReadingProgressEntity progress) {
        return readingProgressJPARepository.save(progress);
    }

    public Optional<ReadingProgressEntity> findByUserIdAndBookId(Long userId, Long bookId) {
        return readingProgressJPARepository.findByUserIdAndBookId(userId, bookId);
    }

    public List<ReadingProgressEntity> findRecentlyRead(Long userId) {
        return readingProgressJPARepository.findByUserIdOrderByLastReadAtDesc(userId);
    }

    public List<ReadingProgressEntity> findBookmarked(Long userId) {
        return readingProgressJPARepository.findByUserIdAndIsBookmarkedTrue(userId);
    }
}