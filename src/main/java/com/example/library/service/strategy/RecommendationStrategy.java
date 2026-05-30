package com.example.library.service.strategy;

import com.example.library.model.Book;

import java.util.List;

public interface RecommendationStrategy {
    List<Book> recommend(String patronId, int limit);
}
