// ReadingProgressEntity.java
package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_progress",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "book_id"}))
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReadingProgressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private BookEntity book;

    // Resume reading from this page
    @Column(name = "current_page")
    private int currentPage = 1;

    // Used for recently read feature
    @Column(name = "last_read_at")
    private LocalDateTime lastReadAt;

    // True when completion_rate hits 100%
    @Column(name = "is_completed")
    private boolean isCompleted = false;

    // PLUS plan feature
    @Column(name = "is_bookmarked")
    private boolean isBookmarked = false;
}