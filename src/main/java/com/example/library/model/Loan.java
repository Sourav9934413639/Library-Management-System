package com.example.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class Loan {
    private final String id;
    private final String copyId;
    private final String patronId;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String copyId, String patronId, LocalDate checkoutDate, LocalDate dueDate) {
        this(UUID.randomUUID().toString(), copyId, patronId, checkoutDate, dueDate, null);
    }

    public Loan(String id, String copyId, String patronId, LocalDate checkoutDate, LocalDate dueDate, LocalDate returnDate) {
        this.id = requireText(id, "Loan id");
        this.copyId = requireText(copyId, "Copy id");
        this.patronId = requireText(patronId, "Patron id");
        this.checkoutDate = checkoutDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public String id() {
        return id;
    }

    public String copyId() {
        return copyId;
    }

    public String patronId() {
        return patronId;
    }

    public LocalDate checkoutDate() {
        return checkoutDate;
    }

    public LocalDate dueDate() {
        return dueDate;
    }

    public LocalDate returnDate() {
        return returnDate;
    }

    public boolean isOpen() {
        return returnDate == null;
    }

    public void close(LocalDate returnDate) {
        if (!isOpen()) {
            throw new IllegalStateException("Loan is already closed");
        }
        this.returnDate = returnDate;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }
}
