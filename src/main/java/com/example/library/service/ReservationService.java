package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.BookCopy;
import com.example.library.model.CopyStatus;
import com.example.library.model.Reservation;
import com.example.library.repository.BookCopyRepository;
import com.example.library.repository.PatronRepository;
import com.example.library.repository.ReservationRepository;

import java.util.logging.Logger;

public class ReservationService {
    private static final Logger LOGGER = Logger.getLogger(ReservationService.class.getName());

    private final ReservationRepository reservationRepository;
    private final BookCopyRepository copyRepository;
    private final PatronRepository patronRepository;
    private final NotificationService notificationService;

    public ReservationService(ReservationRepository reservationRepository,
                              BookCopyRepository copyRepository,
                              PatronRepository patronRepository,
                              NotificationService notificationService) {
        this.reservationRepository = reservationRepository;
        this.copyRepository = copyRepository;
        this.patronRepository = patronRepository;
        this.notificationService = notificationService;
    }

    public Reservation reserve(String isbn, String patronId, String branchId) {
        patronRepository.findById(patronId)
                .orElseThrow(() -> new LibraryException("Patron not found: " + patronId));
        boolean hasAvailableCopy = copyRepository.findFirstByIsbnAndBranchAndStatus(isbn, branchId, CopyStatus.AVAILABLE).isPresent();
        if (hasAvailableCopy) {
            throw new LibraryException("A copy is already available; reservation is not needed");
        }
        Reservation reservation = new Reservation(isbn, patronId, branchId);
        LOGGER.info(() -> "Created reservation " + reservation.id() + " for patron " + patronId);
        return reservationRepository.save(reservation);
    }

    public void notifyNextReservation(BookCopy returnedCopy) {
        reservationRepository.findOldestActiveByIsbnAndBranchId(returnedCopy.isbn(), returnedCopy.branchId())
                .ifPresent(reservation -> {
                    reservation.fulfill();
                    reservationRepository.save(reservation);
                    notificationService.notifyAvailability(reservation.patronId(), reservation.isbn(), reservation.branchId());
                    LOGGER.info(() -> "Fulfilled reservation " + reservation.id());
                });
    }
}
