package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        // ---------- 1. Демонстрация проверок конструкторов ----------
        System.out.println("=== Проверка корректных продуктов ===");
        try {
            Product apple = new SimpleProduct("Яблоко", 50);
            Product bread = new SimpleProduct("Хлеб", 30);
            Product cheese = new DiscountedProduct("Сыр", 150, 20);
            Product butter = new DiscountedProduct("Масло", 120, 10);
            Product milk = new FixPriceProduct("Молоко");
            System.out.println("Все корректные продукты созданы успешно");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Некорректные продукты SimpleProduct ===");
        try {
            Product badName = new SimpleProduct("", 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            Product badPrice = new SimpleProduct("Мясо", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            Product nullName = new SimpleProduct(null, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Некорректные продукты DiscountedProduct ===");
        try {
            Product badBasePrice = new DiscountedProduct("Колбаса", -10, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            Product badDiscountLow = new DiscountedProduct("Колбаса", 200, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            Product badDiscountHigh = new DiscountedProduct("Колбаса", 200, 105);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Некорректные статьи ===");
        try {
            Article a = new Article("", "Содержимое");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            Article a = new Article("Заголовок", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // ---------- 2. Демонстрация работы поискового движка ----------
        System.out.println("\n=== Создание поискового движка и добавление объектов ===");
        SearchEngine engine = new SearchEngine(10);

        // Корректные продукты
        Product apple = new SimpleProduct("Яблоко", 50);
        Product bread = new SimpleProduct("Хлеб", 30);
        Product cheese = new DiscountedProduct("Сыр", 150, 20);
        Product butter = new DiscountedProduct("Масло", 120, 10);
        Product milk = new FixPriceProduct("Молоко");

        // Статьи
        Article article1 = new Article("Полезные свойства яблок", "Яблоки богаты витаминами. Яблоки улучшают пищеварение.");
        Article article2 = new Article("Как выбрать сыр", "Сыр должен иметь приятный запах. Сыр бывает разный.");
        Article article3 = new Article("Молочные продукты в рационе", "Молоко и кефир полезны для костей.");
        Article article4 = new Article("Хлеб – всему голова", "Хлеб из цельного зерна полезнее белого хлеба.");

        engine.add(apple);
        engine.add(bread);
        engine.add(cheese);
        engine.add(butter);
        engine.add(milk);
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);
        engine.add(article4);

        // Поиск наиболее подходящего (успешный)
        System.out.println("\n=== Поиск наиболее подходящего (существующий запрос) ===");
        try {
            Searchable best = engine.searchBest("яблоко");
            System.out.println("Наиболее подходящий результат: " + best.getStringRepresentation());
            System.out.println("Его поисковый термин: " + best.getSearchTerm());
        } catch (BestResultNotFound e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        try {
            Searchable best = engine.searchBest("сыр");
            System.out.println("Наиболее подходящий результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        // Поиск, когда нет совпадений (исключение)
        System.out.println("\n=== Поиск наиболее подходящего (несуществующий запрос) ===");
        try {
            Searchable best = engine.searchBest("ананас");
            // если дошли сюда, значит нашли, но такого быть не должно
            System.out.println("Найден: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ожидаемое исключение: " + e.getMessage());
        }

        // Дополнительно: запрос, который встречается несколько раз в одном объекте
        System.out.println("\n=== Запрос с несколькими вхождениями ===");
        try {
            Searchable best = engine.searchBest("Яблоки"); // в статье "Полезные свойства яблок" встречается дважды
            System.out.println("Наиболее подходящий: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Исключение: " + e.getMessage());
        }
    }
}