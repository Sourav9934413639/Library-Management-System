package com.example.library.repository;

import com.example.library.model.Loan;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLoanRepository implements LoanRepository {
    private final Map<String, Loan> loans = new LinkedHashMap<>();

    @Override
    public Loan save(Loan entity) {
        loans.put(entity.id(), entity);
        return entity;
    }

    @Override
    public Optional<Loan> findById(String id) {
        return Optional.ofNullable(loans.get(id));
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    @Override
    public void deleteById(String id) {
        loans.remove(id);
    }

    @Override
    public Optional<Loan> findOpenLoanByCopyId(String copyId) {
        return loans.values().stream()
                .filter(loan -> loan.copyId().equals(copyId))
                .filter(Loan::isOpen)
                .findFirst();
    }

    @Override
    public List<Loan> findByPatronId(String patronId) {
        return loans.values().stream()
                .filter(loan -> loan.patronId().equals(patronId))
                .toList();
    }
}
