// BookContentRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.BookContentEntity;
import com.readsphere.exception.BookNotFoundException;
import com.readsphere.repository.jpa.BookContentJPARepository;
import org.springframework.stereotype.Repository;

@Repository
public class BookContentRepository {

    private final BookContentJPARepository bookContentJPARepository;

    public BookContentRepository(BookContentJPARepository bookContentJPARepository) {
        this.bookContentJPARepository = bookContentJPARepository;
    }

    public BookContentEntity findByBookId(Long bookId) {
        return bookContentJPARepository.findByBookId(bookId)
                .orElseThrow(() -> new BookNotFoundException(
                        "No content found for book ID: " + bookId));
    }

    public BookContentEntity save(BookContentEntity content) {
        return bookContentJPARepository.save(content);
    }
}