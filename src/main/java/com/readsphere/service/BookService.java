// BookService.java
package com.readsphere.service;

import com.readsphere.dto.*;
import com.readsphere.entity.*;
import com.readsphere.exception.*;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookContentRepository bookContentRepository;
    private final ReadingSessionRepository readingSessionRepository;
    private final PhysicalPurchaseLinkRepository physicalPurchaseLinkRepository;

    public BookService(BookRepository bookRepository,
                       BookContentRepository bookContentRepository,
                       ReadingSessionRepository readingSessionRepository,
                       PhysicalPurchaseLinkRepository physicalPurchaseLinkRepository) {
        this.bookRepository = bookRepository;
        this.bookContentRepository = bookContentRepository;
        this.readingSessionRepository = readingSessionRepository;
        this.physicalPurchaseLinkRepository = physicalPurchaseLinkRepository;
    }

    public List<BookEntity> getAllBooks() {
        return bookRepository.findAllAvailable();
    }

    public BookEntity getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public BookEntity addBook(BookDto dto) {
        BookEntity book = BookEntity.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .isbn(dto.getIsbn())
                .genre(dto.getGenre())
                .language(dto.getLanguage() != null ? dto.getLanguage() : "English")
                .publishedYear(dto.getPublishedYear())
                .coverImageUrl(dto.getCoverImageUrl())
                .averageRating(BigDecimal.ZERO)
                .totalReads(0)
                .isAvailable(true)
                .build();
        return bookRepository.save(book);
    }

    // Subscription-gated read access
    public BookContentEntity readBook(Long bookId, UserEntity user) {
        BookEntity book = bookRepository.findById(bookId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("This book is currently unavailable");
        }

        // Enforce subscription limit
        // -1 means unlimited — PRO/PREMIUM skip this check
        if (user.getPlan().getBooksPerMonth() != -1) {
            LocalDateTime startOfMonth = LocalDate.now().withDayOfMonth(1).atStartOfDay();
            int booksReadThisMonth = readingSessionRepository
                    .countBooksReadThisMonth(user.getId(), startOfMonth);

            if (booksReadThisMonth >= user.getPlan().getBooksPerMonth()) {
                throw new SubscriptionLimitExceededException(
                        "Monthly book limit reached. Upgrade your plan to read more.");
            }
        }

        // Increment popularity counter
        book.setTotalReads(book.getTotalReads() + 1);
        bookRepository.save(book);

        return bookContentRepository.findByBookId(bookId);
    }

    // Physical purchase with subscription discount
    public PhysicalPurchaseResponseDto buyPhysical(Long bookId, UserEntity user) {
        PhysicalPurchaseLinkEntity link = physicalPurchaseLinkRepository.findByBookId(bookId);

        if (!link.isActive()) {
            throw new BookNotAvailableException("Purchase link is currently unavailable");
        }

        int discountPercent = user.getPlan().getDiscountPercent();
        BigDecimal originalPrice = link.getPrice();
        BigDecimal discountMultiplier = BigDecimal.ONE
                .subtract(BigDecimal.valueOf(discountPercent)
                        .divide(BigDecimal.valueOf(100)));
        BigDecimal finalPrice = originalPrice
                .multiply(discountMultiplier)
                .setScale(2, RoundingMode.HALF_UP);

        return PhysicalPurchaseResponseDto.builder()
                .vendorName(link.getVendorName())
                .purchaseUrl(link.getPurchaseUrl())
                .originalPrice(originalPrice)
                .finalPrice(finalPrice)
                .discountPercent(discountPercent)
                .build();
    }
}