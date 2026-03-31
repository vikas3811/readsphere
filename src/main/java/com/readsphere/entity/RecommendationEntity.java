// RecommendationEntity.java
package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "recommendations",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "book_id"}))
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class RecommendationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private BookEntity book;

    // Higher = shown first
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal score;

    // e.g. "Because you finished Clean Code"
    @Column(length = 255)
    private String reason;

    @CreationTimestamp
    @Column(name = "generated_at")
    private LocalDateTime generatedAt;

    // Frontend shows NEW badge on unseen recommendations
    @Column(name = "is_seen")
    private boolean isSeen = false;
}