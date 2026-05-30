package com.example.library;

import com.example.library.repository.InMemoryBookCopyRepository;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.repository.InMemoryPatronRepository;
import com.example.library.service.BookService;
import com.example.library.service.PatronService;
import com.example.library.service.RecommendationService;
import com.example.library.service.strategy.HistoryAndPreferenceRecommendationStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RecommendationServiceTest {
    @Test
    void recommendsPreferredGenresAndExcludesAlreadyBorrowedBooks() {
        var bookRepository = new InMemoryBookRepository();
        var patronRepository = new InMemoryPatronRepository();
        var bookService = new BookService(bookRepository, new InMemoryBookCopyRepository());
        var patronService = new PatronService(patronRepository);
        var recommendationService = new RecommendationService(
                new HistoryAndPreferenceRecommendationStrategy(bookRepository, patronRepository)
        );

        bookService.addBook("Clean Architecture", "Robert C. Martin", "9780134494166", 2017, "Software Engineering");
        bookService.addBook("The Hobbit", "J. R. R. Tolkien", "9780547928227", 1937, "Fantasy");
        var patron = patronService.addPatron("Neha Rao", "neha@example.com");
        patronService.addPreference(patron.id(), "Fantasy");
        patron.addBorrowedIsbn("9780134494166");

        var recommendations = recommendationService.recommendForPatron(patron.id(), 2);

        assertEquals(1, recommendations.size());
        assertEquals("The Hobbit", recommendations.get(0).title());
    }
}
