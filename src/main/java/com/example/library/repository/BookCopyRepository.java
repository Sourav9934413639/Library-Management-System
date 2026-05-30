package com.example.library.repository;

import com.example.library.model.BookCopy;
import com.example.library.model.CopyStatus;

import java.util.List;
import java.util.Optional;

public interface BookCopyRepository extends Repository<String, BookCopy> {
    List<BookCopy> findByIsbn(String isbn);

    List<BookCopy> findByBranchId(String branchId);

    Optional<BookCopy> findFirstByIsbnAndBranchAndStatus(String isbn, String branchId, CopyStatus status);

    List<BookCopy> findByStatus(CopyStatus status);
}
