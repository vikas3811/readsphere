// BookJPARepository.java
package com.readsphere.repository.jpa;

import com.readsphere.entity.BookEntity;
import com.readsphere.enums.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookJPARepository extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    List<BookEntity> findByGenre(Genre genre);
    List<BookEntity> findByAuthor(String author);
    List<BookEntity> findByIsAvailableTrue();
    // Trending — sorted by most reads
    List<BookEntity> findByOrderByTotalReadsDesc();
}