// BookEntity.java
package com.readsphere.entity;

import com.readsphere.enums.Genre;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "books")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false, unique = true)
    private String isbn;

    // Stored as string — "FICTION" not 0,1,2
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genre genre;

    @Column(columnDefinition = "VARCHAR(30) DEFAULT 'English'")
    private String language;

    private Integer publishedYear;

    @Column(name = "cover_image_url", length = 500)
    private String coverImageUrl;

    // Updated when sessions complete
    @Column(name = "average_rating", precision = 3, scale = 2)
    private BigDecimal averageRating = BigDecimal.ZERO;

    // Trending signal — incremented on every session start
    @Column(name = "total_reads")
    private Integer totalReads = 0;

    // Admin can disable without deleting
    @Column(name = "is_available", nullable = false)
    private boolean isAvailable = true;
}