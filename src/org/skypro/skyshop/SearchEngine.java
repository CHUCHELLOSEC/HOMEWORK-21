package org.skypro.skyshop.search;

import org.skypro.skyshop.Searchable;
import java.util.*;

public class SearchEngine {
    private final List<Searchable> items = new LinkedList<>(); // внутреннее хранилище

    public void add(Searchable item) {
        items.add(item);
    }

    // Возвращает TreeMap, отсортированный по имени (ключ – имя, значение – объект)
    public TreeMap<String, Searchable> search(String query) {
        TreeMap<String, Searchable> resultMap = new TreeMap<>();
        for (Searchable item : items) {
            if (item.getSearchTerm().contains(query)) {
                // Если несколько объектов с одинаковым именем — последний перезапишет
                resultMap.put(item.getName(), item);
            }
        }
        return resultMap;
    }

    // Поиск наиболее подходящего (без изменений)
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