// BookRepository.java
package com.readsphere.repository.imp;

import com.readsphere.entity.BookEntity;
import com.readsphere.enums.Genre;
import com.readsphere.exception.BookNotFoundException;
import com.readsphere.exception.IsbnAlreadyExistsException;
import com.readsphere.repository.jpa.BookJPARepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class BookRepository {

    private final BookJPARepository bookJPARepository;

    public BookRepository(BookJPARepository bookJPARepository) {
        this.bookJPARepository = bookJPARepository;
    }

    public BookEntity save(BookEntity book) {
        try {
            return bookJPARepository.save(book);
        } catch (DataIntegrityViolationException e) {
            throw new IsbnAlreadyExistsException("ISBN already exists: " + book.getIsbn());
        }
    }

    public BookEntity findById(Long id) {
        return bookJPARepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));
    }

    public List<BookEntity> findAll() {
        return bookJPARepository.findAll();
    }

    public List<BookEntity> findAllAvailable() {
        return bookJPARepository.findByIsAvailableTrue();
    }

    public List<BookEntity> findByGenre(Genre genre) {
        return bookJPARepository.findByGenre(genre);
    }

    public List<BookEntity> findByAuthor(String author) {
        return bookJPARepository.findByAuthor(author);
    }

    public List<BookEntity> findTopTrending() {
        return bookJPARepository.findByOrderByTotalReadsDesc();
    }
}