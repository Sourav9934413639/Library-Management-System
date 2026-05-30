package com.example.library.service.observer;

public interface AvailabilityObserver {
    void onBookAvailable(String patronId, String isbn, String branchId);
}
