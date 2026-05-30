package com.example.library.service.observer;

import java.util.logging.Logger;

public class LoggingAvailabilityObserver implements AvailabilityObserver {
    private static final Logger LOGGER = Logger.getLogger(LoggingAvailabilityObserver.class.getName());

    @Override
    public void onBookAvailable(String patronId, String isbn, String branchId) {
        LOGGER.info(() -> "Notification for patron " + patronId + ": ISBN " + isbn + " is available at branch " + branchId);
    }
}
