package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.service.strategy.RecommendationStrategy;

import java.util.List;

public class RecommendationService {
    private final RecommendationStrategy recommendationStrategy;

    public RecommendationService(RecommendationStrategy recommendationStrategy) {
        this.recommendationStrategy = recommendationStrategy;
    }

    public List<Book> recommendForPatron(String patronId, int limit) {
        return recommendationStrategy.recommend(patronId, limit);
    }
}
