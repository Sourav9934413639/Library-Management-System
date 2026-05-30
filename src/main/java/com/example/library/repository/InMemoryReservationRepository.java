package com.example.library.repository;

import com.example.library.model.Reservation;
import com.example.library.model.ReservationStatus;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<String, Reservation> reservations = new LinkedHashMap<>();

    @Override
    public Reservation save(Reservation entity) {
        reservations.put(entity.id(), entity);
        return entity;
    }

    @Override
    public Optional<Reservation> findById(String id) {
        return Optional.ofNullable(reservations.get(id));
    }

    @Override
    public List<Reservation> findAll() {
        return new ArrayList<>(reservations.values());
    }

    @Override
    public void deleteById(String id) {
        reservations.remove(id);
    }

    @Override
    public List<Reservation> findActiveByIsbnAndBranchId(String isbn, String branchId) {
        return reservations.values().stream()
                .filter(reservation -> reservation.isbn().equals(isbn))
                .filter(reservation -> reservation.branchId().equals(branchId))
                .filter(reservation -> reservation.status() == ReservationStatus.ACTIVE)
                .sorted(Comparator.comparing(Reservation::createdAt))
                .toList();
    }

    @Override
    public Optional<Reservation> findOldestActiveByIsbnAndBranchId(String isbn, String branchId) {
        return findActiveByIsbnAndBranchId(isbn, branchId).stream().findFirst();
    }
}
