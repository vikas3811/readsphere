// RecommendationService.java
package com.readsphere.service;

import com.readsphere.entity.*;
import com.readsphere.enums.Genre;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    // Scoring constants — from design doc
    private static final int SCORE_GENRE_HIGH_COMPLETION = 30;
    private static final int SCORE_SAME_AUTHOR = 20;
    private static final int SCORE_TRENDING = 15;
    private static final int SCORE_LANGUAGE_MATCH = 10;
    private static final int SCORE_HIGH_RATING = 10;

    private static final BigDecimal COMPLETION_THRESHOLD = BigDecimal.valueOf(80);
    private static final BigDecimal HIGH_RATING_THRESHOLD = BigDecimal.valueOf(4.0);
    private static final int TRENDING_READS_THRESHOLD = 100;
    private static final int TOP_N = 10;

    private final RecommendationRepository recommendationRepository;
    private final ReadingSessionRepository readingSessionRepository;
    private final BookRepository bookRepository;

    public RecommendationService(RecommendationRepository recommendationRepository,
                                 ReadingSessionRepository readingSessionRepository,
                                 BookRepository bookRepository) {
        this.recommendationRepository = recommendationRepository;
        this.readingSessionRepository = readingSessionRepository;
        this.bookRepository = bookRepository;
    }

    public List<RecommendationEntity> getRecommendations(UserEntity user) {
        return recommendationRepository.findByUserIdSorted(user.getId());
    }

    // POST /recommendations/refresh
    public List<RecommendationEntity> refreshRecommendations(UserEntity user) {
        List<ReadingSessionEntity> sessions =
                readingSessionRepository.findByUserId(user.getId());

        // Step 1 — extract behaviour signals
        Set<Genre> highCompletionGenres = extractHighCompletionGenres(sessions);
        Set<String> authorsRead = extractAuthors(sessions);
        String preferredLanguage = extractPreferredLanguage(sessions);
        Set<Long> booksAlreadyRead = extractReadBookIds(sessions);

        // Step 2 — get all unread, available books
        List<BookEntity> unreadBooks = bookRepository.findAllAvailable().stream()
                .filter(book -> !booksAlreadyRead.contains(book.getId()))
                .collect(Collectors.toList());

        // Step 3 — score each unread book
        List<RecommendationEntity> scored = new ArrayList<>();
        for (BookEntity book : unreadBooks) {
            double score = calculateScore(book, highCompletionGenres,
                    authorsRead, preferredLanguage);
            String reason = buildReason(book, highCompletionGenres, authorsRead, sessions);

            scored.add(RecommendationEntity.builder()
                    .user(user)
                    .book(book)
                    .score(BigDecimal.valueOf(score))
                    .reason(reason)
                    .isSeen(false)
                    .build());
        }

        // Step 4 — sort, take top N
        List<RecommendationEntity> topN = scored.stream()
                .sorted((a, b) -> b.getScore().compareTo(a.getScore()))
                .limit(TOP_N)
                .collect(Collectors.toList());

        // Step 5 — delete old, save new
        recommendationRepository.deleteByUserId(user.getId());
        recommendationRepository.saveAll(topN);

        return topN;
    }

    private double calculateScore(BookEntity book, Set<Genre> highCompletionGenres,
                                  Set<String> authorsRead, String preferredLanguage) {
        double score = 0;

        if (highCompletionGenres.contains(book.getGenre()))
            score += SCORE_GENRE_HIGH_COMPLETION;

        if (authorsRead.contains(book.getAuthor()))
            score += SCORE_SAME_AUTHOR;

        if (book.getTotalReads() != null && book.getTotalReads() > TRENDING_READS_THRESHOLD)
            score += SCORE_TRENDING;

        if (preferredLanguage != null && preferredLanguage.equals(book.getLanguage()))
            score += SCORE_LANGUAGE_MATCH;

        if (book.getAverageRating() != null &&
                book.getAverageRating().compareTo(HIGH_RATING_THRESHOLD) > 0)
            score += SCORE_HIGH_RATING;

        return score;
    }

    private Set<Genre> extractHighCompletionGenres(List<ReadingSessionEntity> sessions) {
        return sessions.stream()
                .filter(s -> s.getCompletionRate().compareTo(COMPLETION_THRESHOLD) >= 0)
                .map(s -> s.getBook().getGenre())
                .collect(Collectors.toSet());
    }

    private Set<String> extractAuthors(List<ReadingSessionEntity> sessions) {
        return sessions.stream()
                .map(s -> s.getBook().getAuthor())
                .collect(Collectors.toSet());
    }

    private String extractPreferredLanguage(List<ReadingSessionEntity> sessions) {
        return sessions.stream()
                .map(s -> s.getBook().getLanguage())
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(l -> l, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("English");
    }

    private Set<Long> extractReadBookIds(List<ReadingSessionEntity> sessions) {
        return sessions.stream()
                .map(s -> s.getBook().getId())
                .collect(Collectors.toSet());
    }

    private String buildReason(BookEntity book, Set<Genre> highCompletionGenres,
                               Set<String> authorsRead, List<ReadingSessionEntity> sessions) {
        if (highCompletionGenres.contains(book.getGenre())) {
            return sessions.stream()
                    .filter(s -> s.getBook().getGenre() == book.getGenre() &&
                            s.getCompletionRate().compareTo(COMPLETION_THRESHOLD) >= 0)
                    .map(s -> "Because you finished " + s.getBook().getTitle())
                    .findFirst()
                    .orElse("Based on your reading history");
        }
        if (authorsRead.contains(book.getAuthor())) {
            return "Because you read " + book.getAuthor();
        }
        return "Trending on ReadSphere";
    }
}