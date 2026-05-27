package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.*;

public class App {
    public static void main(String[] args) {
        // ---------- 1. Корзина (теперь на HashMap) ----------
        System.out.println("=== Работа с корзиной ===");
        Product apple = new SimpleProduct("Яблоко", 50);
        Product bread = new SimpleProduct("Хлеб", 30);
        Product cheese = new DiscountedProduct("Сыр", 150, 20);
        Product butter = new DiscountedProduct("Масло", 120, 10);
        Product milk = new FixPriceProduct("Молоко");
        Product cookies = new FixPriceProduct("Печенье");

        ProductBasket basket = new ProductBasket();
        basket.addProduct(apple);
        basket.addProduct(bread);
        basket.addProduct(cheese);
        basket.addProduct(butter);
        basket.addProduct(milk);
        basket.addProduct(cookies); // добавляем шестой – теперь возможно

        System.out.println("Содержимое после добавления:");
        basket.printBasket();

        // Удаление существующего продукта
        System.out.println("\n=== Удаляем 'Яблоко' ===");
        List<Product> removed = basket.removeProductsByName("Яблоко");
        System.out.println("Удалено:");
        if (removed.isEmpty()) System.out.println("Список пуст");
        else for (Product p : removed) System.out.println(" - " + p.getName());

        System.out.println("\nКорзина после удаления:");
        basket.printBasket();

        // Удаление несуществующего
        System.out.println("\n=== Удаляем 'Колбаса' ===");
        removed = basket.removeProductsByName("Колбаса");
        System.out.println("Удалено:");
        if (removed.isEmpty()) System.out.println("Список пуст");

        // ---------- 2. Поисковый движок (TreeMap) ----------
        System.out.println("\n=== Поисковый движок ===");
        SearchEngine engine = new SearchEngine();
        engine.add(apple);
        engine.add(bread);
        engine.add(cheese);
        engine.add(butter);
        engine.add(milk);
        engine.add(cookies);

        Article article1 = new Article("Полезные свойства яблок",
                "Яблоки богаты витаминами. Яблоки улучшают пищеварение.");
        Article article2 = new Article("Как выбрать сыр",
                "Сыр должен иметь приятный запах. Сыр бывает разный.");
        engine.add(article1);
        engine.add(article2);

        String query = "яблок";
        System.out.println("Поиск по запросу \"" + query + "\":");
        TreeMap<String, Searchable> result = engine.search(query);
        if (result.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            for (Searchable s : result.values()) {
                System.out.println(s.getStringRepresentation());
            }
        }

        query = "сыр";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        result = engine.search(query);
        for (Searchable s : result.values()) {
            System.out.println(s.getStringRepresentation());
        }

        query = "хлеб";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        result = engine.search(query);
        for (Searchable s : result.values()) {
            System.out.println(s.getStringRepresentation());
        }

        // ---------- 3. Демонстрация searchBest ----------
        System.out.println("\n=== Поиск наиболее подходящего ===");
        try {
            Searchable best = engine.searchBest("яблоко");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
        try {
            Searchable best = engine.searchBest("ананас");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ожидаемое исключение: " + e.getMessage());
        }
    }
}