package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.BookCopy;
import com.example.library.model.LibraryBranch;
import com.example.library.repository.BookCopyRepository;
import com.example.library.repository.BranchRepository;

import java.util.List;
import java.util.logging.Logger;

public class BranchService {
    private static final Logger LOGGER = Logger.getLogger(BranchService.class.getName());

    private final BranchRepository branchRepository;
    private final BookCopyRepository copyRepository;

    public BranchService(BranchRepository branchRepository, BookCopyRepository copyRepository) {
        this.branchRepository = branchRepository;
        this.copyRepository = copyRepository;
    }

    public LibraryBranch addBranch(String name, String address) {
        LibraryBranch branch = new LibraryBranch(name, address);
        LOGGER.info(() -> "Adding branch " + branch.id());
        return branchRepository.save(branch);
    }

    public BookCopy transferCopy(String copyId, String destinationBranchId) {
        requireBranch(destinationBranchId);
        BookCopy copy = copyRepository.findById(copyId)
                .orElseThrow(() -> new LibraryException("Book copy not found: " + copyId));
        copy.moveToBranch(destinationBranchId);
        LOGGER.info(() -> "Transferred copy " + copyId + " to branch " + destinationBranchId);
        return copyRepository.save(copy);
    }

    public List<LibraryBranch> allBranches() {
        return branchRepository.findAll();
    }

    private LibraryBranch requireBranch(String branchId) {
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new LibraryException("Branch not found: " + branchId));
    }
}
