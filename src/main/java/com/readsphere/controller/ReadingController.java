// ReadingController.java
package com.readsphere.controller;

import com.readsphere.entity.*;
import com.readsphere.service.ReadingService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/reading")
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @PostMapping("/start/{bookId}")
    public ResponseEntity<ReadingSessionEntity> startSession(@PathVariable Long bookId,
                                                             HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(readingService.startSession(bookId, user));
    }

    @PutMapping("/end/{sessionId}")
    public ResponseEntity<ReadingSessionEntity> endSession(@PathVariable Long sessionId,
                                                           @RequestBody Map<String, Integer> body,
                                                           HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(readingService.endSession(sessionId, body.get("pagesRead"), user));
    }

    @PutMapping("/progress/{bookId}")
    public ResponseEntity<ReadingProgressEntity> updateProgress(@PathVariable Long bookId,
                                                                @RequestBody Map<String, Integer> body,
                                                                HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(readingService.updateProgress(bookId, user, body.get("currentPage")));
    }

    @GetMapping("/history")
    public ResponseEntity<List<ReadingSessionEntity>> getHistory(HttpServletRequest request) {
        UserEntity user = (UserEntity) request.getAttribute("currentUser");
        return ResponseEntity.ok(readingService.getReadingHistory(user));
    }
}