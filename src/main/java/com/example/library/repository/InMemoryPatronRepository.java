package com.example.library.repository;

import com.example.library.model.Patron;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryPatronRepository implements PatronRepository {
    private final Map<String, Patron> patrons = new LinkedHashMap<>();

    @Override
    public Patron save(Patron entity) {
        patrons.put(entity.id(), entity);
        return entity;
    }

    @Override
    public Optional<Patron> findById(String id) {
        return Optional.ofNullable(patrons.get(id));
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(patrons.values());
    }

    @Override
    public void deleteById(String id) {
        patrons.remove(id);
    }
}
