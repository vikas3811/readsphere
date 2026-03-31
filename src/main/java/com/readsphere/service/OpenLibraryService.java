package com.readsphere.service;

import com.readsphere.dto.openlibrary.*;
import com.readsphere.entity.*;
import com.readsphere.enums.Genre;
import com.readsphere.repository.imp.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.math.BigDecimal;
import java.util.*;

@Service
public class OpenLibraryService {

    private static final String BASE_URL = "https://openlibrary.org";
    private static final String COVER_URL = "https://covers.openlibrary.org/b/id/%s-L.jpg";

    private final WebClient webClient;
    private final BookRepository bookRepository;
    private final BookContentRepository bookContentRepository;

    public OpenLibraryService(BookRepository bookRepository,
                              BookContentRepository bookContentRepository) {
        this.webClient = WebClient.builder()
                .baseUrl(BASE_URL)
                .build();
        this.bookRepository = bookRepository;
        this.bookContentRepository = bookContentRepository;
    }

    // Search and return raw results to frontend
    public List<OpenLibraryBook> searchBooks(String query, int limit) {
        OpenLibrarySearchResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search.json")
                        .queryParam("q", query)
                        .queryParam("limit", limit)
                        .queryParam("fields",
                                "key,title,author_name,isbn,subject," +
                                        "language,first_publish_year,cover_i,number_of_pages_median")
                        .build())
                .retrieve()
                .bodyToMono(OpenLibrarySearchResponse.class)
                .block();

        if (response == null || response.getDocs() == null) {
            return Collections.emptyList();
        }

        return response.getDocs();
    }

    // Import a book from OpenLibrary into our DB
    public BookEntity importBook(String openLibraryKey) {
        // Fetch book details from OpenLibrary
        OpenLibraryBook book = webClient.get()
                .uri("/search.json?q=" + openLibraryKey + "&limit=1")
                .retrieve()
                .bodyToMono(OpenLibrarySearchResponse.class)
                .block()
                .getDocs()
                .get(0);

        return saveBookToDatabase(book);
    }

    // Import multiple books by search query — useful for seeding
    public List<BookEntity> importBooksByQuery(String query, int limit) {
        List<OpenLibraryBook> books = searchBooks(query, limit);
        List<BookEntity> saved = new ArrayList<>();

        for (OpenLibraryBook book : books) {
            try {
                BookEntity saved1 = saveBookToDatabase(book);
                saved.add(saved1);
            } catch (Exception e) {
                // Skip duplicates — ISBN already exists in our DB
                // Continue importing the rest
                System.out.println("Skipping duplicate: " + book.getTitle());
            }
        }

        return saved;
    }

    private BookEntity saveBookToDatabase(OpenLibraryBook openLibraryBook) {
        // Extract first ISBN — books can have multiple editions
        String isbn = (openLibraryBook.getIsbn() != null && !openLibraryBook.getIsbn().isEmpty())
                ? openLibraryBook.getIsbn().get(0)
                : generateFallbackIsbn(openLibraryBook.getTitle());

        // Extract first author
        String author = (openLibraryBook.getAuthorName() != null
                && !openLibraryBook.getAuthorName().isEmpty())
                ? openLibraryBook.getAuthorName().get(0)
                : "Unknown Author";

        // Map subject to our Genre enum
        Genre genre = mapSubjectToGenre(openLibraryBook.getSubject());

        // Extract language
        String language = (openLibraryBook.getLanguage() != null
                && !openLibraryBook.getLanguage().isEmpty())
                ? mapLanguageCode(openLibraryBook.getLanguage().get(0))
                : "English";

        // Build cover image URL
        String coverUrl = openLibraryBook.getCoverId() != null
                ? String.format(COVER_URL, openLibraryBook.getCoverId())
                : null;

        // Save BookEntity
        BookEntity bookEntity = BookEntity.builder()
                .title(openLibraryBook.getTitle())
                .author(author)
                .isbn(isbn)
                .genre(genre)
                .language(language)
                .publishedYear(openLibraryBook.getFirstPublishYear())
                .coverImageUrl(coverUrl)
                .averageRating(BigDecimal.ZERO)
                .totalReads(0)
                .isAvailable(true)
                .build();

        BookEntity savedBook = bookRepository.save(bookEntity);

        // Save BookContentEntity — preview URL from Open Library
        // Full content URL is null unless book is in public domain
        int totalPages = openLibraryBook.getNumberOfPages() != null
                ? openLibraryBook.getNumberOfPages()
                : 200; // fallback

        String previewUrl = BASE_URL + openLibraryBook.getKey();

        BookContentEntity content = BookContentEntity.builder()
                .book(savedBook)
                .totalPages(totalPages)
                .previewUrl(previewUrl)   // Open Library page
                .contentUrl(null)          // set manually for subscribed content
                .build();

        bookContentRepository.save(content);

        return savedBook;
    }

    // Maps OpenLibrary subjects to our Genre enum
    private Genre mapSubjectToGenre(List<String> subjects) {
        if (subjects == null || subjects.isEmpty()) return Genre.NON_FICTION;

        String combined = subjects.stream()
                .map(String::toLowerCase)
                .reduce("", (a, b) -> a + " " + b);

        if (combined.contains("fiction") || combined.contains("novel"))
            return Genre.FICTION;
        if (combined.contains("science") || combined.contains("physics")
                || combined.contains("biology"))
            return Genre.SCIENCE;
        if (combined.contains("technology") || combined.contains("programming")
                || combined.contains("computer"))
            return Genre.TECHNOLOGY;
        if (combined.contains("history") || combined.contains("historical"))
            return Genre.HISTORY;
        if (combined.contains("biography") || combined.contains("autobiography"))
            return Genre.BIOGRAPHY;
        if (combined.contains("self-help") || combined.contains("self help")
                || combined.contains("personal development"))
            return Genre.SELF_HELP;
        if (combined.contains("mystery") || combined.contains("thriller"))
            return Genre.MYSTERY;
        if (combined.contains("romance") || combined.contains("love"))
            return Genre.ROMANCE;
        if (combined.contains("fantasy") || combined.contains("magic"))
            return Genre.FANTASY;

        return Genre.NON_FICTION; // default
    }

    // Maps language codes to readable names
    private String mapLanguageCode(String code) {
        return switch (code.toLowerCase()) {
            case "eng" -> "English";
            case "hin" -> "Hindi";
            case "spa" -> "Spanish";
            case "fre", "fra" -> "French";
            case "ger", "deu" -> "German";
            case "jpn" -> "Japanese";
            default -> "English";
        };
    }

    // If no ISBN — generate one from title hash
    // Not ideal but prevents null constraint violation
    private String generateFallbackIsbn(String title) {
        return "OL" + Math.abs(title.hashCode() % 9999999999L);
    }
}