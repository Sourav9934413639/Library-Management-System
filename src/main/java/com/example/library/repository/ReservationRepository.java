package com.example.library.repository;

import com.example.library.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends Repository<String, Reservation> {
    List<Reservation> findActiveByIsbnAndBranchId(String isbn, String branchId);

    Optional<Reservation> findOldestActiveByIsbnAndBranchId(String isbn, String branchId);
}
