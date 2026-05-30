package com.example.library.controller;

import com.example.library.model.BookCopy;
import com.example.library.model.LibraryBranch;
import com.example.library.service.BranchService;

import java.util.List;

public class BranchController {
    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    public LibraryBranch addBranch(String name, String address) {
        return branchService.addBranch(name, address);
    }

    public BookCopy transferCopy(String copyId, String destinationBranchId) {
        return branchService.transferCopy(copyId, destinationBranchId);
    }

    public List<LibraryBranch> allBranches() {
        return branchService.allBranches();
    }
}
