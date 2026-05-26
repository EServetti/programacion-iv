package com.emilio.ejercicio_12.security;

import com.emilio.ejercicio_12.exceptions.InvalidApiKeyException;
import com.emilio.ejercicio_12.models.Application;
import com.emilio.ejercicio_12.repository.ApplicationRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

@Component
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    public static final String HEADER = "X-API-KEY";

    private final ApplicationRepository applicationRepository;
    private final HandlerExceptionResolver resolver;

    public ApiKeyAuthFilter(ApplicationRepository applicationRepository,
                            @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) {
        this.applicationRepository = applicationRepository;
        this.resolver = resolver;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        if (!isProtected(request)) {
            chain.doFilter(request, response);
            return;
        }

        try {
            String rawKey = request.getHeader(HEADER);
            if (rawKey == null || rawKey.isBlank()) {
                throw new InvalidApiKeyException("Falta cabecera " + HEADER);
            }

            UUID apiKey;
            try {
                apiKey = UUID.fromString(rawKey);
            } catch (IllegalArgumentException e) {
                throw new InvalidApiKeyException("X-API-KEY con formato inválido");
            }

            Application app = applicationRepository.findByApiKey(apiKey)
                    .orElseThrow(() -> new InvalidApiKeyException("X-API-KEY no reconocida"));

            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(app, null, Collections.emptyList());
            SecurityContextHolder.getContext().setAuthentication(auth);

            chain.doFilter(request, response);
        } catch (InvalidApiKeyException ex) {
            resolver.resolveException(request, response, null, ex);
        }
    }

    private boolean isProtected(HttpServletRequest request) {
        return "POST".equalsIgnoreCase(request.getMethod())
                && "/api/log".equals(request.getServletPath());
    }
}