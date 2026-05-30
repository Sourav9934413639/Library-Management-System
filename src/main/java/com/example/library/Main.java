package com.example.library;

import com.example.library.controller.BookController;
import com.example.library.controller.BranchController;
import com.example.library.controller.LendingController;
import com.example.library.controller.PatronController;
import com.example.library.model.Book;
import com.example.library.model.LibraryBranch;
import com.example.library.model.Patron;
import com.example.library.repository.InMemoryBookCopyRepository;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.repository.InMemoryBranchRepository;
import com.example.library.repository.InMemoryLoanRepository;
import com.example.library.repository.InMemoryPatronRepository;
import com.example.library.repository.InMemoryReservationRepository;
import com.example.library.service.BookService;
import com.example.library.service.BranchService;
import com.example.library.service.InventoryService;
import com.example.library.service.LendingService;
import com.example.library.service.NotificationService;
import com.example.library.service.PatronService;
import com.example.library.service.RecommendationService;
import com.example.library.service.ReservationService;
import com.example.library.service.strategy.HistoryAndPreferenceRecommendationStrategy;
import com.example.library.view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        var bookRepository = new InMemoryBookRepository();
        var copyRepository = new InMemoryBookCopyRepository();
        var branchRepository = new InMemoryBranchRepository();
        var patronRepository = new InMemoryPatronRepository();
        var loanRepository = new InMemoryLoanRepository();
        var reservationRepository = new InMemoryReservationRepository();

        var notificationService = new NotificationService();
        var bookService = new BookService(bookRepository, copyRepository);
        var branchService = new BranchService(branchRepository, copyRepository);
        var patronService = new PatronService(patronRepository);
        var reservationService = new ReservationService(reservationRepository, copyRepository, patronRepository, notificationService);
        var lendingService = new LendingService(copyRepository, loanRepository, patronRepository, reservationService);
        var inventoryService = new InventoryService(copyRepository);
        var recommendationService = new RecommendationService(
                new HistoryAndPreferenceRecommendationStrategy(bookRepository, patronRepository)
        );

        var bookController = new BookController(bookService);
        var branchController = new BranchController(branchService);
        var patronController = new PatronController(patronService);
        var lendingController = new LendingController(lendingService, inventoryService, reservationService, recommendationService);
        var view = new ConsoleView();

        LibraryBranch central = branchController.addBranch("Central Library", "Main Street");
        Book cleanCode = bookController.addBook("Clean Code", "Robert C. Martin", "9780132350884", 2008, "Software Engineering");
        Book effectiveJava = bookController.addBook("Effective Java", "Joshua Bloch", "9780134685991", 2018, "Software Engineering");
        bookController.addCopy(cleanCode.isbn(), central.id());
        bookController.addCopy(effectiveJava.isbn(), central.id());

        Patron patron = patronController.addPatron("Asha Sharma", "asha@example.com");
        patronController.addPreference(patron.id(), "Software Engineering");
        lendingController.checkoutFirstAvailable(cleanCode.isbn(), patron.id(), central.id());

        view.printLine("Books by Robert C. Martin: " + bookController.searchByAuthor("martin"));
        view.printLine("Borrowed copies: " + lendingController.borrowedCopies());
        view.printLine("Recommendations: " + lendingController.recommendBooks(patron.id(), 3));
    }
}
