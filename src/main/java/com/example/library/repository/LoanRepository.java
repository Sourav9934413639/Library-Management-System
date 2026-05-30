package com.example.library.repository;

import com.example.library.model.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository extends Repository<String, Loan> {
    Optional<Loan> findOpenLoanByCopyId(String copyId);

    List<Loan> findByPatronId(String patronId);
}
