package com.example.library.service;

import com.example.library.model.BookCopy;
import com.example.library.model.CopyStatus;
import com.example.library.repository.BookCopyRepository;

import java.util.List;

public class InventoryService {
    private final BookCopyRepository copyRepository;

    public InventoryService(BookCopyRepository copyRepository) {
        this.copyRepository = copyRepository;
    }

    public List<BookCopy> availableCopies() {
        return copyRepository.findByStatus(CopyStatus.AVAILABLE);
    }

    public List<BookCopy> borrowedCopies() {
        return copyRepository.findByStatus(CopyStatus.BORROWED);
    }

    public List<BookCopy> copiesAtBranch(String branchId) {
        return copyRepository.findByBranchId(branchId);
    }
}
