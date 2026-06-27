package com.kartik.ratelimiter.filter;

import com.kartik.ratelimiter.service.TokenBucketService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final TokenBucketService tokenBucketService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // Try API Key first
        String clientId = request.getHeader("X-API-KEY");

        // Fallback to IP Address
        if (clientId == null || clientId.isBlank()) {
            clientId = request.getRemoteAddr();
        }

        if (!tokenBucketService.allowRequest(clientId)) {
            response.setStatus(429);
            response.getWriter().write("Too Many Requests");
            return;
        }
        filterChain.doFilter(request, response);
    }
}