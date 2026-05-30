package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.BookCopy;
import com.example.library.service.BookService;

import java.util.List;

public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public Book addBook(String title, String author, String isbn, int publicationYear, String genre) {
        return bookService.addBook(title, author, isbn, publicationYear, genre);
    }

    public Book updateBook(String isbn, String title, String author, int publicationYear, String genre) {
        return bookService.updateBook(isbn, title, author, publicationYear, genre);
    }

    public void removeBook(String isbn) {
        bookService.removeBook(isbn);
    }

    public BookCopy addCopy(String isbn, String branchId) {
        return bookService.addCopy(isbn, branchId);
    }

    public List<Book> searchByTitle(String title) {
        return bookService.searchByTitle(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookService.searchByAuthor(author);
    }

    public Book searchByIsbn(String isbn) {
        return bookService.searchByIsbn(isbn);
    }
}
