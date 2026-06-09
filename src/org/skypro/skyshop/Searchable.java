package org.skypro.skyshop.search;

import org.skypro.skyshop.Searchable;
import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {
    private final Set<Searchable> items = new HashSet<>();

    public void add(Searchable item) {
        items.add(item);
    }

    // Переписан на Stream API
    public Set<Searchable> search(String query) {
        return items.stream()
                .filter(item -> item.getSearchTerm().contains(query))
                .collect(Collectors.toCollection(() -> new TreeSet<>(
                        (s1, s2) -> {
                            int lenCmp = Integer.compare(s2.getName().length(), s1.getName().length());
                            if (lenCmp != 0) return lenCmp;
                            return s1.getName().compareTo(s2.getName());
                        }
                )));
    }

    // searchBest и countOccurrences остаются без изменений
    public Searchable searchBest(String query) throws BestResultNotFound {
        Searchable best = null;
        int maxCount = -1;
        for (Searchable item : items) {
            String term = item.getSearchTerm();
            int count = countOccurrences(term, query);
            if (count > maxCount) {
                maxCount = count;
                best = item;
            }
        }
        if (best == null || maxCount == 0) {
            throw new BestResultNotFound(query);
        }
        return best;
    }

    private int countOccurrences(String text, String substring) {
        if (substring == null || substring.isEmpty()) return 0;
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(substring, index)) != -1) {
            count++;
            index += substring.length();
        }
        return count;
    }
}