package com.example.library.repository;

import com.example.library.model.Book;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> books = new LinkedHashMap<>();

    @Override
    public Book save(Book entity) {
        books.put(entity.isbn(), entity);
        return entity;
    }

    @Override
    public Optional<Book> findById(String id) {
        return findByIsbn(id);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    @Override
    public List<Book> findByTitle(String title) {
        return filterBy(book -> book.title().toLowerCase(Locale.ROOT).contains(title.toLowerCase(Locale.ROOT)));
    }

    @Override
    public List<Book> findByAuthor(String author) {
        return filterBy(book -> book.author().toLowerCase(Locale.ROOT).contains(author.toLowerCase(Locale.ROOT)));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public void deleteById(String id) {
        books.remove(id);
    }

    private List<Book> filterBy(java.util.function.Predicate<Book> predicate) {
        return books.values().stream().filter(predicate).toList();
    }
}
