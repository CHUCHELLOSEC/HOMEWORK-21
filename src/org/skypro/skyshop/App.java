package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.*;

public class App {
    public static void main(String[] args) {
        // === Проверка работы SearchEngine (Set + TreeSet) ===
        SearchEngine engine = new SearchEngine();

        // Добавляем продукты
        Product p1 = new SimpleProduct("Апельсин", 80);
        Product p2 = new SimpleProduct("Яблоко", 50);
        Product p3 = new SimpleProduct("Яблоко", 60); // дубликат по имени – не добавится!
        Product p4 = new DiscountedProduct("Арбуз", 200, 10);
        Product p5 = new FixPriceProduct("Манго");

        // Добавляем статьи
        Article a1 = new Article("Очень длинное название статьи про яблоки", "Текст...");
        Article a2 = new Article("Яблоки", "Короткое название");
        Article a3 = new Article("Абрикосы", "Ещё одна статья");

        engine.add(p1);
        engine.add(p2);
        engine.add(p3);   // не добавится (имя "Яблоко" уже есть)
        engine.add(p4);
        engine.add(p5);
        engine.add(a1);
        engine.add(a2);
        engine.add(a3);

        // Поиск по слову "яблок"
        String query = "яблок";
        System.out.println("Поиск по запросу \"" + query + "\":");
        Set<Searchable> results = engine.search(query);
        for (Searchable s : results) {
            System.out.println(s.getStringRepresentation() + " (длина имени: " + s.getName().length() + ")");
        }

        // Поиск по слову "абр"
        query = "абр";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        results = engine.search(query);
        for (Searchable s : results) {
            System.out.println(s.getStringRepresentation() + " (длина имени: " + s.getName().length() + ")");
        }

        // Поиск, где нет результатов
        query = "ананас";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        results = engine.search(query);
        if (results.isEmpty()) System.out.println("Ничего не найдено");

        // Проверка, что дубликат не добавился
        System.out.println("\n=== Проверка уникальности имён ===");
        engine.add(new SimpleProduct("Яблоко", 100)); // не добавится
        engine.add(new Article("Яблоки", "Другая статья")); // добавится, имя "Яблоки" отличается
        System.out.println("Количество уникальных элементов в SearchEngine: " + engine.search("").size());
    }
}