// PhysicalPurchaseLinkEntity.java
package com.readsphere.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "physical_purchase_links")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PhysicalPurchaseLinkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "book_id", unique = true, nullable = false)
    private BookEntity book;

    @Column(name = "vendor_name", nullable = false)
    private String vendorName;

    @Column(name = "purchase_url", nullable = false, length = 500)
    private String purchaseUrl;

    // Base price — discount applied in service layer
    @Column(precision = 8, scale = 2)
    private BigDecimal price;

    // Admin can disable broken links without deleting
    @Column(name = "is_active")
    private boolean isActive = true;
}