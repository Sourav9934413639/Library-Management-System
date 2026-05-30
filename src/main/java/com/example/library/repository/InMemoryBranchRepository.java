package com.example.library.repository;

import com.example.library.model.LibraryBranch;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryBranchRepository implements BranchRepository {
    private final Map<String, LibraryBranch> branches = new LinkedHashMap<>();

    @Override
    public LibraryBranch save(LibraryBranch entity) {
        branches.put(entity.id(), entity);
        return entity;
    }

    @Override
    public Optional<LibraryBranch> findById(String id) {
        return Optional.ofNullable(branches.get(id));
    }

    @Override
    public List<LibraryBranch> findAll() {
        return new ArrayList<>(branches.values());
    }

    @Override
    public void deleteById(String id) {
        branches.remove(id);
    }
}
