package com.example.library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class Patron {
    private final String id;
    private String name;
    private String email;
    private final List<String> borrowingHistory = new ArrayList<>();
    private final Set<String> preferences = new LinkedHashSet<>();

    public Patron(String name, String email) {
        this(UUID.randomUUID().toString(), name, email);
    }

    public Patron(String id, String name, String email) {
        this.id = requireText(id, "Patron id");
        updateContact(name, email);
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String email() {
        return email;
    }

    public List<String> borrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public Set<String> preferences() {
        return Collections.unmodifiableSet(preferences);
    }

    public void updateContact(String name, String email) {
        this.name = requireText(name, "Patron name");
        this.email = requireText(email, "Patron email");
    }

    public void addBorrowedIsbn(String isbn) {
        borrowingHistory.add(requireText(isbn, "ISBN"));
    }

    public void addPreference(String preference) {
        preferences.add(requireText(preference, "Preference"));
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }
}
