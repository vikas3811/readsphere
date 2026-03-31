package com.readsphere.controller;

import com.readsphere.dto.openlibrary.OpenLibraryBook;
import com.readsphere.entity.BookEntity;
import com.readsphere.service.OpenLibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/library")
public class OpenLibraryController {

    private final OpenLibraryService openLibraryService;

    public OpenLibraryController(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }

    // Search Open Library — returns raw results for frontend to display
    // GET /library/search?q=clean+code&limit=10
    @GetMapping("/search")
    public ResponseEntity<List<OpenLibraryBook>> search(
            @RequestParam String q,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(openLibraryService.searchBooks(q, limit));
    }

    // Import a single book into ReadSphere DB
    // POST /library/import?key=/works/OL45804W
    @PostMapping("/import")
    public ResponseEntity<BookEntity> importBook(@RequestParam String key) {
        return ResponseEntity.ok(openLibraryService.importBook(key));
    }

    // Import multiple books by search — for seeding the catalog
    // POST /library/import/bulk?q=programming&limit=20
    @GetMapping("/import/bulk")
    public ResponseEntity<List<BookEntity>> importBulk(
            @RequestParam String q,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(openLibraryService.importBooksByQuery(q, limit));
    }
}