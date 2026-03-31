package com.readsphere.filter;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import com.readsphere.entity.UserEntity;
import com.readsphere.service.AuthService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

@Component
public class FirebaseTokenFilter extends OncePerRequestFilter {

    private final AuthService authService;

    public FirebaseTokenFilter(AuthService authService) {
        this.authService = authService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // No token — let SecurityConfig decide if route is public
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extract token — remove "Bearer " prefix
        String token = authHeader.substring(7);

        try {
            // Verify token with Firebase
            FirebaseToken decoded = FirebaseAuth.getInstance().verifyIdToken(token);

            // Resolve Firebase UID → our UserEntity
            UserEntity user = authService.getUserFromFirebaseUid(decoded.getUid());

            // Attach user to request — controllers pull it via request.getAttribute("currentUser")
            request.setAttribute("currentUser", user);

            // Tell Spring Security this request is authenticated
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            decoded.getUid(), null, Collections.emptyList());
            SecurityContextHolder.getContext().setAuthentication(auth);

        } catch (Exception e) {
            // Token invalid or expired — block request immediately
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\"error\": \"Invalid or expired Firebase token\"}"
            );
            return;
        }

        filterChain.doFilter(request, response);
    }
}