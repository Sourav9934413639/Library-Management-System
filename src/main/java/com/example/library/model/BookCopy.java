package com.example.library.model;

import java.util.Objects;
import java.util.UUID;

public class BookCopy {
    private final String id;
    private final String isbn;
    private String branchId;
    private CopyStatus status;

    public BookCopy(String isbn, String branchId) {
        this(UUID.randomUUID().toString(), isbn, branchId, CopyStatus.AVAILABLE);
    }

    public BookCopy(String id, String isbn, String branchId, CopyStatus status) {
        this.id = requireText(id, "Copy id");
        this.isbn = requireText(isbn, "ISBN");
        this.branchId = requireText(branchId, "Branch id");
        this.status = Objects.requireNonNull(status, "Status is required");
    }

    public String id() {
        return id;
    }

    public String isbn() {
        return isbn;
    }

    public String branchId() {
        return branchId;
    }

    public CopyStatus status() {
        return status;
    }

    public void moveToBranch(String branchId) {
        this.branchId = requireText(branchId, "Branch id");
    }

    public void markAvailable() {
        status = CopyStatus.AVAILABLE;
    }

    public void markBorrowed() {
        status = CopyStatus.BORROWED;
    }

    public boolean isAvailableAt(String branchId) {
        return status == CopyStatus.AVAILABLE && this.branchId.equals(branchId);
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "BookCopy{" +
                "id='" + id + '\'' +
                ", isbn='" + isbn + '\'' +
                ", branchId='" + branchId + '\'' +
                ", status=" + status +
                '}';
    }

}
