// ReadingSessionEntity.java
package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_sessions")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReadingSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private BookEntity book;

    @CreationTimestamp
    @Column(name = "started_at")
    private LocalDateTime startedAt;

    // NULL while session is active
    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    @Column(name = "pages_read")
    private int pagesRead = 0;

    // 0.00 to 100.00 — primary recommendation signal
    @Column(name = "completion_rate", precision = 5, scale = 2)
    private BigDecimal completionRate = BigDecimal.ZERO;

    // Minutes spent reading
    @Column(name = "session_duration")
    private int sessionDuration = 0;
}