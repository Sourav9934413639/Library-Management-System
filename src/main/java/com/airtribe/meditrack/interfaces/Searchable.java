package com.airtribe.meditrack.interfaces;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public interface Searchable<T> {
    List<T> searchByName(String name);

    default List<String> containsIgnoreCase(List<String> values, String query) {
        String normalized = query.toLowerCase(Locale.ROOT);
        return values.stream()
                .filter(value -> value.toLowerCase(Locale.ROOT).contains(normalized))
                .collect(Collectors.toList());
    }
}
