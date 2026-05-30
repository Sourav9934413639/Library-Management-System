package com.example.library;

import com.example.library.exception.LibraryException;
import com.example.library.repository.InMemoryBookCopyRepository;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.service.BookService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BookServiceTest {
    @Test
    void addsAndSearchesBooksByTitleAuthorAndIsbn() {
        BookService service = new BookService(new InMemoryBookRepository(), new InMemoryBookCopyRepository());

        service.addBook("Design Patterns", "Erich Gamma", "9780201633610", 1994, "Software Engineering");

        assertEquals("Design Patterns", service.searchByIsbn("9780201633610").title());
        assertEquals(1, service.searchByTitle("design").size());
        assertEquals(1, service.searchByAuthor("gamma").size());
    }

    @Test
    void rejectsDuplicateIsbn() {
        BookService service = new BookService(new InMemoryBookRepository(), new InMemoryBookCopyRepository());

        service.addBook("Refactoring", "Martin Fowler", "9780134757599", 2018, "Software Engineering");

        assertThrows(LibraryException.class,
                () -> service.addBook("Other", "Author", "9780134757599", 2020, "General"));
    }
}
