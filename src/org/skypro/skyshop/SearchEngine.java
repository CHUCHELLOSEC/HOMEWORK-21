package org.skypro.skyshop.search;

import org.skypro.skyshop.Searchable;

public class SearchEngine {
    private final Searchable[] items;
    private int size;

    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
        this.size = 0;
    }

    public void add(Searchable item) {
        if (size < items.length) {
            items[size] = item;
            size++;
        } else {
            System.out.println("Невозможно добавить элемент, поисковый движок заполнен");
        }
    }

    // Обычный поиск (первые 5 результатов)
    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int foundCount = 0;
        for (int i = 0; i < size && foundCount < 5; i++) {
            if (items[i].getSearchTerm().contains(query)) {
                results[foundCount] = items[i];
                foundCount++;
            }
        }
        return results;
    }

    // Новый метод: поиск наиболее подходящего элемента
    public Searchable searchBest(String query) throws BestResultNotFound {
        Searchable best = null;
        int maxCount = -1;

        for (int i = 0; i < size; i++) {
            Searchable item = items[i];
            if (item == null) continue;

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

    // Подсчёт количества вхождений подстроки в строку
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
