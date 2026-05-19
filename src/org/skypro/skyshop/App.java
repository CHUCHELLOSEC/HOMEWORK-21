package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.List;

public class App {
    public static void main(String[] args) {
        // ---------- 1. Демонстрация корзины (без сообщения о переполнении) ----------
        System.out.println("=== Работа с корзиной ===");
        Product apple = new SimpleProduct("Яблоко", 50);
        Product bread = new SimpleProduct("Хлеб", 30);
        Product cheese = new DiscountedProduct("Сыр", 150, 20);
        Product butter = new DiscountedProduct("Масло", 120, 10);
        Product milk = new FixPriceProduct("Молоко");
        Product cookies = new FixPriceProduct("Печенье");

        ProductBasket basket = new ProductBasket();

        // Добавляем 6 продуктов – теперь это возможно (список не имеет фиксированного размера)
        basket.addProduct(apple);
        basket.addProduct(bread);
        basket.addProduct(cheese);
        basket.addProduct(butter);
        basket.addProduct(milk);
        basket.addProduct(cookies);  // больше нет сообщения "Невозможно добавить"

        System.out.println("Содержимое корзины после добавления 6 товаров:");
        basket.printBasket();

        // ---------- 2. Демонстрация удаления продукта по имени ----------
        System.out.println("\n=== Удаление существующего продукта (Яблоко) ===");
        List<Product> removed = basket.removeProductsByName("Яблоко");
        System.out.println("Удалённые продукты:");
        if (removed.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product p : removed) {
                System.out.println(" - " + p.getName() + " (цена " + p.getPrice() + ")");
            }
        }

        System.out.println("\nСодержимое корзины после удаления:");
        basket.printBasket();

        System.out.println("\n=== Удаление несуществующего продукта (Колбаса) ===");
        removed = basket.removeProductsByName("Колбаса");
        System.out.println("Удалённые продукты:");
        if (removed.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Product p : removed) {
                System.out.println(" - " + p.getName());
            }
        }

        System.out.println("\nСодержимое корзины после попытки удаления:");
        basket.printBasket();

        // ---------- 3. Демонстрация SearchEngine со списком результатов ----------
        System.out.println("\n=== Поисковый движок (возвращает все результаты) ===");
        SearchEngine engine = new SearchEngine();

        // Добавляем товары и статьи
        engine.add(apple);   // Яблоко
        engine.add(bread);   // Хлеб
        engine.add(cheese);  // Сыр
        engine.add(butter);  // Масло
        engine.add(milk);    // Молоко
        engine.add(cookies); // Печенье

        Article article1 = new Article("Полезные свойства яблок", "Яблоки богаты витаминами. Яблоки улучшают пищеварение.");
        Article article2 = new Article("Как выбрать сыр", "Сыр должен иметь приятный запах. Сыр бывает разный.");
        engine.add(article1);
        engine.add(article2);

        // Поиск по запросу
        String query = "яблок";
        System.out.println("Поиск по запросу \"" + query + "\":");
        List<Searchable> results = engine.search(query);
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            for (Searchable s : results) {
                System.out.println(s.getStringRepresentation());
            }
        }

        query = "сыр";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        results = engine.search(query);
        for (Searchable s : results) {
            System.out.println(s.getStringRepresentation());
        }

        query = "хлеб";
        System.out.println("\nПоиск по запросу \"" + query + "\":");
        results = engine.search(query);
        for (Searchable s : results) {
            System.out.println(s.getStringRepresentation());
        }

        // ---------- 4. Демонстрация searchBest (из предыдущего ДЗ) ----------
        System.out.println("\n=== Поиск наиболее подходящего ===");
        try {
            Searchable best = engine.searchBest("яблоко");
            System.out.println("Наиболее подходящий: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            Searchable best = engine.searchBest("ананас");
            System.out.println("Наиболее подходящий: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ожидаемое исключение: " + e.getMessage());
        }
    }
}