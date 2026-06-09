package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;

import java.util.Set;

public class App {
    public static void main(String[] args) {
        // === Корзина ===
        ProductBasket basket = new ProductBasket();
        Product apple = new SimpleProduct("Яблоко", 50);
        Product bread = new SimpleProduct("Хлеб", 30);
        Product cheese = new DiscountedProduct("Сыр", 150, 20);
        Product butter = new DiscountedProduct("Масло", 120, 10);
        Product milk = new FixPriceProduct("Молоко");
        Product cookies = new FixPriceProduct("Печенье");

        basket.addProduct(apple);
        basket.addProduct(bread);
        basket.addProduct(cheese);
        basket.addProduct(butter);
        basket.addProduct(milk);
        basket.addProduct(cookies);

        System.out.println("Содержимое корзины:");
        basket.printBasket();
        System.out.println("Общая стоимость: " + basket.getTotalCost());

        // === Поисковый движок ===
        SearchEngine engine = new SearchEngine();
        engine.add(apple);
        engine.add(bread);
        engine.add(cheese);
        engine.add(butter);
        engine.add(milk);
        engine.add(cookies);

        Article a1 = new Article("Очень длинное название про яблоки", "Яблоки полезны");
        Article a2 = new Article("Яблоки", "Коротко о яблоках");
        engine.add(a1);
        engine.add(a2);

        System.out.println("\nПоиск по 'яблок':");
        Set<Searchable> results = engine.search("яблок");
        results.forEach(s -> System.out.println(s.getStringRepresentation()));

        // Проверка работы best search
        try {
            Searchable best = engine.searchBest("яблок");
            System.out.println("\nЛучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}