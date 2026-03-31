package com.readsphere.repository.jpa;

import com.readsphere.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UserJPARepository extends JpaRepository<UserEntity,Long> {
    // SELECT * FROM users WHERE firebase_uid = ?
    Optional<UserEntity> findByFirebaseUid(String firebaseUid);

    // SELECT * FROM users WHERE email = ?
    Optional<UserEntity> findByEmail(String email);

    // SELECT COUNT(*) > 0 FROM users WHERE firebase_uid = ?
    boolean existsByFirebaseUid(String firebaseUid);

    // SELECT COUNT(*) > 0 FROM users WHERE email = ?
    boolean existsByEmail(String email);
}
