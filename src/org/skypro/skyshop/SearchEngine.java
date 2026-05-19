package org.skypro.skyshop.search;

import org.skypro.skyshop.Searchable;
import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
    private final LinkedList<Searchable> items = new LinkedList<>();

    public void add(Searchable item) {
        items.add(item);
    }

    // Возвращает ВСЕ подходящие результаты (не только 5)
    public List<Searchable> search(String query) {
        List<Searchable> results = new LinkedList<>();
        for (Searchable item : items) {
            if (item.getSearchTerm().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    // Метод поиска наиболее подходящего (остаётся без изменений)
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