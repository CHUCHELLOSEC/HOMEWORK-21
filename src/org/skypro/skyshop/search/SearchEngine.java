package org.skypro.skyshop.search;

import org.skypro.skyshop.Searchable;
import org.skypro.skyshop.article.Article;

import java.util.*;

public class SearchEngine {
    private final Set<Searchable> items = new HashSet<>();

    public void add(Article item) {
        items.add(item); // дубликаты не добавятся благодаря equals/hashCode
    }

    // Возвращает TreeSet с сортировкой: от самого длинного имени к самому короткому,
    // при равной длине – по алфавиту
    public Set<Searchable> search(String query) {
        TreeSet<Searchable> resultSet = new TreeSet<>((s1, s2) -> {
            int lenCmp = Integer.compare(s2.getName().length(), s1.getName().length());
            if (lenCmp != 0) return lenCmp;
            return s1.getName().compareTo(s2.getName());
        });

        for (Searchable item : items) {
            if (item.getSearchTerm().contains(query)) {
                resultSet.add(item);
            }
        }
        return resultSet;
    }

    // Метод поиска наиболее подходящего (без изменений)
    public Searchable searchBest(String query) throws org.skypro.skyshop.search.BestResultNotFound {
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
            throw new org.skypro.skyshop.search.BestResultNotFound(query);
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