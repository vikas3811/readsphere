package com.readsphere.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

// What the CLIENT receives
// Hides sensitive fields like firebaseUid
// Flattens nested plan object into simple fields
@Data
@Builder
public class UserResponseDto {

    private Long id;
    private String fullName;
    private String email;
    private LocalDate dob;
    private LocalDateTime createdAt;

    // From plan — flattened, not nested
    private String planName;
    private int booksPerMonth;
    private int discountPercent;
    private boolean canDownload;
}