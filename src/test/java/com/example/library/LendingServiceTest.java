package com.example.library;

import com.example.library.model.CopyStatus;
import com.example.library.repository.InMemoryBookCopyRepository;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.repository.InMemoryLoanRepository;
import com.example.library.repository.InMemoryPatronRepository;
import com.example.library.repository.InMemoryReservationRepository;
import com.example.library.service.BookService;
import com.example.library.service.LendingService;
import com.example.library.service.NotificationService;
import com.example.library.service.PatronService;
import com.example.library.service.ReservationService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LendingServiceTest {
    @Test
    void checkoutAndReturnUpdatesInventoryAndHistory() {
        var copyRepository = new InMemoryBookCopyRepository();
        var patronRepository = new InMemoryPatronRepository();
        var bookService = new BookService(new InMemoryBookRepository(), copyRepository);
        var patronService = new PatronService(patronRepository);
        var reservationService = new ReservationService(new InMemoryReservationRepository(), copyRepository, patronRepository, new NotificationService());
        var lendingService = new LendingService(copyRepository, new InMemoryLoanRepository(), patronRepository, reservationService);

        bookService.addBook("Domain-Driven Design", "Eric Evans", "9780321125217", 2003, "Software Engineering");
        var copy = bookService.addCopy("9780321125217", "branch-1");
        var patron = patronService.addPatron("Ravi Mehta", "ravi@example.com");

        lendingService.checkout(copy.id(), patron.id());

        assertEquals(CopyStatus.BORROWED, copyRepository.findById(copy.id()).orElseThrow().status());
        assertEquals(List.of("9780321125217"), patronService.borrowingHistory(patron.id()));

        lendingService.returnBook(copy.id());

        assertEquals(CopyStatus.AVAILABLE, copyRepository.findById(copy.id()).orElseThrow().status());
    }

    @Test
    void returnBookNotifiesOldestReservation() {
        var copyRepository = new InMemoryBookCopyRepository();
        var patronRepository = new InMemoryPatronRepository();
        var bookService = new BookService(new InMemoryBookRepository(), copyRepository);
        var patronService = new PatronService(patronRepository);
        var notificationService = new NotificationService();
        List<String> notifications = new ArrayList<>();
        notificationService.subscribe((patronId, isbn, branchId) -> notifications.add(patronId + ":" + isbn + ":" + branchId));
        var reservationService = new ReservationService(new InMemoryReservationRepository(), copyRepository, patronRepository, notificationService);
        var lendingService = new LendingService(copyRepository, new InMemoryLoanRepository(), patronRepository, reservationService);

        bookService.addBook("Test-Driven Development", "Kent Beck", "9780321146533", 2002, "Software Engineering");
        var copy = bookService.addCopy("9780321146533", "branch-1");
        var borrower = patronService.addPatron("Borrower", "borrower@example.com");
        var reserver = patronService.addPatron("Reserver", "reserver@example.com");
        lendingService.checkout(copy.id(), borrower.id());
        reservationService.reserve("9780321146533", reserver.id(), "branch-1");

        lendingService.returnBook(copy.id());

        assertFalse(notifications.isEmpty());
        assertEquals(reserver.id() + ":9780321146533:branch-1", notifications.get(0));
    }
}
