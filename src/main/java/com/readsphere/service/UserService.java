package com.readsphere.service;

import com.readsphere.dto.*;
import com.readsphere.entity.UserEntity;
import com.readsphere.mapper.UserMapper;
import com.readsphere.repository.imp.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponseDto getProfile(UserEntity user) {
        return userMapper.toDto(user);
    }

    public UserResponseDto updateProfile(UserEntity user, UpdateProfileRequest request) {
        user.setFullName(request.getFullName());
        user.setDob(request.getDob());
        UserEntity saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }
}