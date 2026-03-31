// AuthController.java
package com.readsphere.controller;

import com.readsphere.entity.UserEntity;
import com.readsphere.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/sync")
    public ResponseEntity<UserEntity> syncUser(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(authService.syncUser(
                body.get("firebaseUid"),
                body.get("email"),
                body.get("fullName")
        ));
    }
}