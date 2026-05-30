package com.example.library.repository;

import com.example.library.model.BookCopy;
import com.example.library.model.CopyStatus;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryBookCopyRepository implements BookCopyRepository {
    private final Map<String, BookCopy> copies = new LinkedHashMap<>();

    @Override
    public BookCopy save(BookCopy entity) {
        copies.put(entity.id(), entity);
        return entity;
    }

    @Override
    public Optional<BookCopy> findById(String id) {
        return Optional.ofNullable(copies.get(id));
    }

    @Override
    public List<BookCopy> findAll() {
        return new ArrayList<>(copies.values());
    }

    @Override
    public void deleteById(String id) {
        copies.remove(id);
    }

    @Override
    public List<BookCopy> findByIsbn(String isbn) {
        return copies.values().stream()
                .filter(copy -> copy.isbn().equals(isbn))
                .toList();
    }

    @Override
    public List<BookCopy> findByBranchId(String branchId) {
        return copies.values().stream()
                .filter(copy -> copy.branchId().equals(branchId))
                .toList();
    }

    @Override
    public Optional<BookCopy> findFirstByIsbnAndBranchAndStatus(String isbn, String branchId, CopyStatus status) {
        return copies.values().stream()
                .filter(copy -> copy.isbn().equals(isbn))
                .filter(copy -> copy.branchId().equals(branchId))
                .filter(copy -> copy.status() == status)
                .findFirst();
    }

    @Override
    public List<BookCopy> findByStatus(CopyStatus status) {
        return copies.values().stream()
                .filter(copy -> copy.status() == status)
                .toList();
    }
}
