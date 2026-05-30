package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.Patron;
import com.example.library.repository.PatronRepository;

import java.util.List;
import java.util.logging.Logger;

public class PatronService {
    private static final Logger LOGGER = Logger.getLogger(PatronService.class.getName());

    private final PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public Patron addPatron(String name, String email) {
        Patron patron = new Patron(name, email);
        LOGGER.info(() -> "Adding patron " + patron.id());
        return patronRepository.save(patron);
    }

    public Patron updatePatron(String patronId, String name, String email) {
        Patron patron = requirePatron(patronId);
        patron.updateContact(name, email);
        LOGGER.info(() -> "Updating patron " + patronId);
        return patronRepository.save(patron);
    }

    public Patron addPreference(String patronId, String preference) {
        Patron patron = requirePatron(patronId);
        patron.addPreference(preference);
        return patronRepository.save(patron);
    }

    public List<String> borrowingHistory(String patronId) {
        return requirePatron(patronId).borrowingHistory();
    }

    public List<Patron> allPatrons() {
        return patronRepository.findAll();
    }

    private Patron requirePatron(String patronId) {
        return patronRepository.findById(patronId)
                .orElseThrow(() -> new LibraryException("Patron not found: " + patronId));
    }
}
