package com.example.library.controller;

import com.example.library.model.Patron;
import com.example.library.service.PatronService;

import java.util.List;

public class PatronController {
    private final PatronService patronService;

    public PatronController(PatronService patronService) {
        this.patronService = patronService;
    }

    public Patron addPatron(String name, String email) {
        return patronService.addPatron(name, email);
    }

    public Patron updatePatron(String patronId, String name, String email) {
        return patronService.updatePatron(patronId, name, email);
    }

    public Patron addPreference(String patronId, String preference) {
        return patronService.addPreference(patronId, preference);
    }

    public List<String> borrowingHistory(String patronId) {
        return patronService.borrowingHistory(patronId);
    }
}
