package com.example.library.service;

import com.example.library.exception.LibraryException;
import com.example.library.model.Book;
import com.example.library.model.BookCopy;
import com.example.library.repository.BookCopyRepository;
import com.example.library.repository.BookRepository;

import java.util.List;
import java.util.logging.Logger;

public class BookService {
    private static final Logger LOGGER = Logger.getLogger(BookService.class.getName());

    private final BookRepository bookRepository;
    private final BookCopyRepository copyRepository;

    public BookService(BookRepository bookRepository, BookCopyRepository copyRepository) {
        this.bookRepository = bookRepository;
        this.copyRepository = copyRepository;
    }

    public Book addBook(String title, String author, String isbn, int publicationYear, String genre) {
        if (bookRepository.findByIsbn(isbn).isPresent()) {
            throw new LibraryException("Book with ISBN already exists: " + isbn);
        }
        Book book = new Book(isbn, title, author, publicationYear, genre);
        LOGGER.info(() -> "Adding book " + isbn);
        return bookRepository.save(book);
    }

    public Book updateBook(String isbn, String title, String author, int publicationYear, String genre) {
        requireBook(isbn);
        Book updated = new Book(isbn, title, author, publicationYear, genre);
        LOGGER.info(() -> "Updating book " + isbn);
        return bookRepository.save(updated);
    }

    public void removeBook(String isbn) {
        requireBook(isbn);
        if (!copyRepository.findByIsbn(isbn).isEmpty()) {
            throw new LibraryException("Cannot remove a book while inventory copies exist");
        }
        LOGGER.info(() -> "Removing book " + isbn);
        bookRepository.deleteById(isbn);
    }

    public BookCopy addCopy(String isbn, String branchId) {
        requireBook(isbn);
        BookCopy copy = new BookCopy(isbn, branchId);
        LOGGER.info(() -> "Adding copy " + copy.id() + " for book " + isbn);
        return copyRepository.save(copy);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public Book searchByIsbn(String isbn) {
        return requireBook(isbn);
    }

    public List<Book> allBooks() {
        return bookRepository.findAll();
    }

    private Book requireBook(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new LibraryException("Book not found: " + isbn));
    }
}
