// ReadingService.java
package com.readsphere.service;

import com.readsphere.entity.*;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReadingService {

    private final ReadingSessionRepository readingSessionRepository;
    private final ReadingProgressRepository readingProgressRepository;
    private final BookRepository bookRepository;
    private final BookContentRepository bookContentRepository;

    public ReadingService(ReadingSessionRepository readingSessionRepository,
                          ReadingProgressRepository readingProgressRepository,
                          BookRepository bookRepository,
                          BookContentRepository bookContentRepository) {
        this.readingSessionRepository = readingSessionRepository;
        this.readingProgressRepository = readingProgressRepository;
        this.bookRepository = bookRepository;
        this.bookContentRepository = bookContentRepository;
    }

    // POST /reading/start/{bookId}
    public ReadingSessionEntity startSession(Long bookId, UserEntity user) {
        BookEntity book = bookRepository.findById(bookId);

        ReadingSessionEntity session = ReadingSessionEntity.builder()
                .user(user)
                .book(book)
                .pagesRead(0)
                .completionRate(BigDecimal.ZERO)
                .sessionDuration(0)
                .build();

        return readingSessionRepository.save(session);
    }

    // PUT /reading/end/{sessionId}
    public ReadingSessionEntity endSession(Long sessionId, int pagesRead, UserEntity user) {
        ReadingSessionEntity session = readingSessionRepository.findById(sessionId);

        LocalDateTime endedAt = LocalDateTime.now();
        long minutes = ChronoUnit.MINUTES.between(session.getStartedAt(), endedAt);

        // completionRate = (pagesRead / totalPages) * 100
        BookContentEntity content = bookContentRepository
                .findByBookId(session.getBook().getId());
        BigDecimal completionRate = BigDecimal.valueOf(pagesRead)
                .divide(BigDecimal.valueOf(content.getTotalPages()), 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);

        session.setEndedAt(endedAt);
        session.setPagesRead(pagesRead);
        session.setSessionDuration((int) minutes);
        session.setCompletionRate(completionRate);

        return readingSessionRepository.save(session);
    }

    // PUT /reading/progress/{bookId}
    public ReadingProgressEntity updateProgress(Long bookId, UserEntity user, int currentPage) {
        BookEntity book = bookRepository.findById(bookId);
        BookContentEntity content = bookContentRepository.findByBookId(bookId);

        // Get existing progress or create new row
        ReadingProgressEntity progress = readingProgressRepository
                .findByUserIdAndBookId(user.getId(), bookId)
                .orElse(ReadingProgressEntity.builder()
                        .user(user)
                        .book(book)
                        .build());

        progress.setCurrentPage(currentPage);
        progress.setLastReadAt(LocalDateTime.now());

        if (currentPage >= content.getTotalPages()) {
            progress.setCompleted(true);
        }

        return readingProgressRepository.save(progress);
    }

    public List<ReadingSessionEntity> getReadingHistory(UserEntity user) {
        return readingSessionRepository.findByUserId(user.getId());
    }

    public List<ReadingProgressEntity> getRecentlyRead(UserEntity user) {
        return readingProgressRepository.findRecentlyRead(user.getId());
    }
}