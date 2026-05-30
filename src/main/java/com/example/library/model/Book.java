package com.example.library.model;

import java.util.Objects;

public record Book(String isbn, String title, String author, int publicationYear, String genre) {
    public Book {
        if (isBlank(isbn)) {
            throw new IllegalArgumentException("ISBN is required");
        }
        if (isBlank(title)) {
            throw new IllegalArgumentException("Title is required");
        }
        if (isBlank(author)) {
            throw new IllegalArgumentException("Author is required");
        }
        if (publicationYear <= 0) {
            throw new IllegalArgumentException("Publication year must be positive");
        }
        isbn = isbn.trim();
        title = title.trim();
        author = author.trim();
        genre = Objects.requireNonNullElse(genre, "General").trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
