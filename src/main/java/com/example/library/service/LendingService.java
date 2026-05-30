package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.BookCopy;
import com.example.library.model.CopyStatus;
import com.example.library.model.Loan;
import com.example.library.model.Patron;
import com.example.library.repository.BookCopyRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.PatronRepository;

import java.time.LocalDate;
import java.util.logging.Logger;

public class LendingService {
    private static final Logger LOGGER = Logger.getLogger(LendingService.class.getName());
    private static final int DEFAULT_LOAN_DAYS = 14;

    private final BookCopyRepository copyRepository;
    private final LoanRepository loanRepository;
    private final PatronRepository patronRepository;
    private final ReservationService reservationService;

    public LendingService(BookCopyRepository copyRepository,
                          LoanRepository loanRepository,
                          PatronRepository patronRepository,
                          ReservationService reservationService) {
        this.copyRepository = copyRepository;
        this.loanRepository = loanRepository;
        this.patronRepository = patronRepository;
        this.reservationService = reservationService;
    }

    public Loan checkout(String copyId, String patronId) {
        BookCopy copy = copyRepository.findById(copyId)
                .orElseThrow(() -> new LibraryException("Book copy not found: " + copyId));
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new LibraryException("Patron not found: " + patronId));
        if (copy.status() != CopyStatus.AVAILABLE) {
            throw new LibraryException("Book copy is not available: " + copyId);
        }

        copy.markBorrowed();
        copyRepository.save(copy);
        patron.addBorrowedIsbn(copy.isbn());
        patronRepository.save(patron);

        Loan loan = new Loan(copy.id(), patron.id(), LocalDate.now(), LocalDate.now().plusDays(DEFAULT_LOAN_DAYS));
        LOGGER.info(() -> "Checked out copy " + copyId + " to patron " + patronId);
        return loanRepository.save(loan);
    }

    public Loan checkoutFirstAvailable(String isbn, String patronId, String branchId) {
        BookCopy copy = copyRepository.findFirstByIsbnAndBranchAndStatus(isbn, branchId, CopyStatus.AVAILABLE)
                .orElseThrow(() -> new LibraryException("No available copy for ISBN " + isbn + " at branch " + branchId));
        return checkout(copy.id(), patronId);
    }

    public Loan returnBook(String copyId) {
        BookCopy copy = copyRepository.findById(copyId)
                .orElseThrow(() -> new LibraryException("Book copy not found: " + copyId));
        Loan loan = loanRepository.findOpenLoanByCopyId(copyId)
                .orElseThrow(() -> new LibraryException("No open loan for copy: " + copyId));

        loan.close(LocalDate.now());
        loanRepository.save(loan);
        copy.markAvailable();
        copyRepository.save(copy);
        reservationService.notifyNextReservation(copy);
        LOGGER.info(() -> "Returned copy " + copyId);
        return loan;
    }
}
