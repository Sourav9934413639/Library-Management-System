package com.example.library.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final String id;
    private final String isbn;
    private final String patronId;
    private final String branchId;
    private final LocalDateTime createdAt;
    private ReservationStatus status;

    public Reservation(String isbn, String patronId, String branchId) {
        this(UUID.randomUUID().toString(), isbn, patronId, branchId, LocalDateTime.now(), ReservationStatus.ACTIVE);
    }

    public Reservation(String id, String isbn, String patronId, String branchId, LocalDateTime createdAt, ReservationStatus status) {
        this.id = requireText(id, "Reservation id");
        this.isbn = requireText(isbn, "ISBN");
        this.patronId = requireText(patronId, "Patron id");
        this.branchId = requireText(branchId, "Branch id");
        this.createdAt = createdAt;
        this.status = status;
    }

    public String id() {
        return id;
    }

    public String isbn() {
        return isbn;
    }

    public String patronId() {
        return patronId;
    }

    public String branchId() {
        return branchId;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public ReservationStatus status() {
        return status;
    }

    public void fulfill() {
        status = ReservationStatus.FULFILLED;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }
}
