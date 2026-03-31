package com.readsphere.dto;

import lombok.*;
import java.math.BigDecimal;

@Data @Builder
public class PhysicalPurchaseResponseDto {
    private String vendorName;
    private String purchaseUrl;
    private BigDecimal originalPrice;
    private BigDecimal finalPrice;
    private int discountPercent;
}