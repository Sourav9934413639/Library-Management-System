package com.example.library.model;

import java.util.UUID;

public record LibraryBranch(String id, String name, String address) {
    public LibraryBranch(String name, String address) {
        this(UUID.randomUUID().toString(), name, address);
    }

    public LibraryBranch {
        if (isBlank(id)) {
            throw new IllegalArgumentException("Branch id is required");
        }
        if (isBlank(name)) {
            throw new IllegalArgumentException("Branch name is required");
        }
        if (isBlank(address)) {
            throw new IllegalArgumentException("Branch address is required");
        }
        id = id.trim();
        name = name.trim();
        address = address.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
