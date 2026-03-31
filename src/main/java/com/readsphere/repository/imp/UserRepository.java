// UserRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.UserEntity;
import com.readsphere.exception.EmailAlreadyExistsException;
import com.readsphere.exception.UserNotFoundException;
import com.readsphere.repository.jpa.UserJPARepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final UserJPARepository userJPARepository;

    public UserRepository(UserJPARepository userJPARepository) {
        this.userJPARepository = userJPARepository;
    }

    public UserEntity save(UserEntity user) {
        try {
            return userJPARepository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new EmailAlreadyExistsException("Email already in use: " + user.getEmail());
        }
    }

    public UserEntity findByFirebaseUid(String uid) {
        return userJPARepository.findByFirebaseUid(uid)
                .orElseThrow(() -> new UserNotFoundException(
                        "No user found with Firebase UID: " + uid));
    }

    public UserEntity findById(Long id) {
        return userJPARepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        "No user found with ID: " + id));
    }

    public boolean existsByFirebaseUid(String uid) {
        return userJPARepository.existsByFirebaseUid(uid);
    }
}