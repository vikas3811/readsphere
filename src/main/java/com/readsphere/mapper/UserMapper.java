package com.readsphere.mapper;

import com.readsphere.dto.UserResponseDto;
import com.readsphere.entity.SubscriptionPlanEntity;
import com.readsphere.entity.UserEntity;
import org.springframework.stereotype.Component;

// Converts UserEntity → UserResponseDto
// One place for all conversion logic
// Controllers just call userMapper.toDto(user)
@Component
public class UserMapper {

    public UserResponseDto toDto(UserEntity user) {
        SubscriptionPlanEntity plan = user.getPlan();
        return UserResponseDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .dob(user.getDob())
                .createdAt(user.getCreatedAt())
                .planName(plan.getName().name())
                .booksPerMonth(plan.getBooksPerMonth())
                .discountPercent(plan.getDiscountPercent())
                .canDownload(plan.isCanDownload())
                .build();
    }
}