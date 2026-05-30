package com.example.library.service;

import com.example.library.service.observer.AvailabilityObserver;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<AvailabilityObserver> observers = new ArrayList<>();

    public void subscribe(AvailabilityObserver observer) {
        observers.add(observer);
    }

    public void notifyAvailability(String patronId, String isbn, String branchId) {
        observers.forEach(observer -> observer.onBookAvailable(patronId, isbn, branchId));
    }
}
