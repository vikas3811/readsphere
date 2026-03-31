// BookContentEntity.java
package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_content")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BookContentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One-to-One — one content row per book
    @OneToOne
    @JoinColumn(name = "book_id", unique = true, nullable = false)
    private BookEntity book;

    // Used to calculate completion_rate
    @Column(name = "total_pages", nullable = false)
    private int totalPages;

    // Full book — subscription required
    @Column(name = "content_url", length = 500)
    private String contentUrl;

    // First chapter — free for all users
    @Column(name = "preview_url", length = 500)
    private String previewUrl;
}