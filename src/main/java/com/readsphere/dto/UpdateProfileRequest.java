package com.readsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

// What CLIENT sends to update their profile
// Only name and dob — email is owned by Firebase
@Data
public class UpdateProfileRequest {

    @NotBlank(message = "Full name cannot be empty")
    @Size(
            min = 2,
            max = 100,
            message = "Full name must be between 2 and 100 characters"
    )
    private String fullName;

    // Optional — can be null
    private LocalDate dob;
}