// BookController.java
package com.readsphere.controller;

import com.readsphere.dto.*;
import com.readsphere.entity.*;
import com.readsphere.service.BookService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookEntity>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookEntity> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<BookEntity> addBook(@RequestBody BookDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(dto));
    }

    @GetMapping("/{id}/read")
    public ResponseEntity<BookContentEntity> readBook(@PathVariable Long id,
                                                      HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(bookService.readBook(id, user));
    }

    @GetMapping("/{id}/buy-physical")
    public ResponseEntity<PhysicalPurchaseResponseDto> buyPhysical(@PathVariable Long id,
                                                                   HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(bookService.buyPhysical(id, user));
    }
}