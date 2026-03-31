// BookContentJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.BookContentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookContentJPARepository extends JpaRepository<BookContentEntity, Long> {
    Optional<BookContentEntity> findByBookId(Long bookId);
}