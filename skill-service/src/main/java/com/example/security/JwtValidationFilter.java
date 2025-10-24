package com.example.security;

import com.example.security.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Simple JWT validation filter for demo local setup.
 * Assumes the JWT secret is identical across services.
 */
public class JwtValidationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtValidationFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                Jws<Claims> claims = jwtUtil.parseToken(token);
                // Token valid; proceed. For demo we don't set SecurityContext.
            } catch (Exception ex) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid or expired token");
                return;
            }
        } else {
            // For protected endpoints, reject if no token. We'll allow GET /api/skill and GET /api/profile for demo.
            String path = request.getRequestURI();
            if (!("/api/skill".equals(path) && "GET".equalsIgnoreCase(request.getMethod()))
                    && !(path.startsWith("/api/profile") && "GET".equalsIgnoreCase(request.getMethod()))) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Missing Authorization token");
                return;
            }
        }
        filterChain.doFilter(request, response);
    }
}
