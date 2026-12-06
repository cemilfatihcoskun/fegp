package com.fatih.fegp.common.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;
import java.time.Instant;
import java.util.List;

// No pun intended
public class ProblemMaker extends ProblemDetail {
    public ProblemMaker(String typeSlug,
                        HttpStatus status,
                        String detail,
                        String path,
                        List<Violation> violations) {
        if (typeSlug == null || typeSlug.isBlank()) {
            typeSlug = "about:blank";
        }
        this.setType(URI.create(String.format("http://localhost:8080/%s", typeSlug)));
        this.setTitle(status.getReasonPhrase());
        this.setStatus(status);
        this.setDetail(detail);
        if ((path == null) || path.isBlank()) {
            path = "about:blank";
        }
        this.setInstance(URI.create(path));
        this.setProperty("timestamp", Instant.now());

        if (violations != null && !violations.isEmpty()) {
            this.setProperty("violations", violations);
        }
    }

    public ProblemMaker(String typeSlug,
                        HttpStatus status,
                        String detail,
                        String path) {
        if (typeSlug == null || typeSlug.isBlank()) {
            typeSlug = "about:blank";
        }
        this.setType(URI.create(String.format("http://localhost:8080/%s", typeSlug)));
        this.setTitle(status.getReasonPhrase());
        this.setStatus(status);
        this.setDetail(detail);
        if ((path == null) || path.isBlank()) {
            path = "UNKNOWN";
        }
        this.setInstance(URI.create(path));
        this.setProperty("timestamp", Instant.now());
    }
}
