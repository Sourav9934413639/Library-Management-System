package com.example.library.service.strategy;

import com.example.library.exception.LibraryException;
import com.example.library.model.Book;
import com.example.library.model.Patron;
import com.example.library.repository.BookRepository;
import com.example.library.repository.PatronRepository;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HistoryAndPreferenceRecommendationStrategy implements RecommendationStrategy {
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public HistoryAndPreferenceRecommendationStrategy(BookRepository bookRepository, PatronRepository patronRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }

    @Override
    public List<Book> recommend(String patronId, int limit) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new LibraryException("Patron not found: " + patronId));
        Set<String> alreadyBorrowed = new HashSet<>(patron.borrowingHistory());

        return bookRepository.findAll().stream()
                .filter(book -> !alreadyBorrowed.contains(book.isbn()))
                .sorted(Comparator
                        .comparing((Book book) -> score(book, patron)).reversed()
                        .thenComparing(Book::title))
                .limit(limit)
                .toList();
    }

    private int score(Book book, Patron patron) {
        int score = 0;
        for (String preference : patron.preferences()) {
            if (book.genre().equalsIgnoreCase(preference)
                    || book.author().equalsIgnoreCase(preference)
                    || book.title().toLowerCase().contains(preference.toLowerCase())) {
                score += 10;
            }
        }
        return score;
    }
}
