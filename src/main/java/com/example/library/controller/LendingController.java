package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.BookCopy;
import com.example.library.model.Loan;
import com.example.library.model.Reservation;
import com.example.library.service.InventoryService;
import com.example.library.service.LendingService;
import com.example.library.service.RecommendationService;
import com.example.library.service.ReservationService;

import java.util.List;

public class LendingController {
    private final LendingService lendingService;
    private final InventoryService inventoryService;
    private final ReservationService reservationService;
    private final RecommendationService recommendationService;

    public LendingController(LendingService lendingService,
                             InventoryService inventoryService,
                             ReservationService reservationService,
                             RecommendationService recommendationService) {
        this.lendingService = lendingService;
        this.inventoryService = inventoryService;
        this.reservationService = reservationService;
        this.recommendationService = recommendationService;
    }

    public Loan checkout(String copyId, String patronId) {
        return lendingService.checkout(copyId, patronId);
    }

    public Loan checkoutFirstAvailable(String isbn, String patronId, String branchId) {
        return lendingService.checkoutFirstAvailable(isbn, patronId, branchId);
    }

    public Loan returnBook(String copyId) {
        return lendingService.returnBook(copyId);
    }

    public Reservation reserve(String isbn, String patronId, String branchId) {
        return reservationService.reserve(isbn, patronId, branchId);
    }

    public List<BookCopy> availableCopies() {
        return inventoryService.availableCopies();
    }

    public List<BookCopy> borrowedCopies() {
        return inventoryService.borrowedCopies();
    }

    public List<Book> recommendBooks(String patronId, int limit) {
        return recommendationService.recommendForPatron(patronId, limit);
    }
}
