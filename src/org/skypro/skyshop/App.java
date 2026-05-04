package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.SearchEngine;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        // ---- Часть 1: демонстрация работы корзины (как в прошлом ДЗ) ----
        org.skypro.skyshop.product.Product apple = new org.skypro.skyshop.product.Product("Яблоко") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };
        org.skypro.skyshop.product.Product bread = new org.skypro.skyshop.product.Product("Хлеб") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };
        org.skypro.skyshop.product.Product cheese = new org.skypro.skyshop.product.Product("Сыр") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };
        org.skypro.skyshop.product.Product butter = new org.skypro.skyshop.product.Product("Масло") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };
        org.skypro.skyshop.product.Product milk = new org.skypro.skyshop.product.Product("Молоко") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };
        org.skypro.skyshop.product.Product cookies = new org.skypro.skyshop.product.Product("Печенье") {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }

            @Override
            public String toString() {
                return "";
            }
        };

        ProductBasket basket = new ProductBasket();

        System.out.println("--- Добавление продуктов ---");
        basket.addProduct(apple);
        basket.addProduct(bread);
        basket.addProduct(cheese);
        basket.addProduct(butter);
        basket.addProduct(milk);
        basket.addProduct(cookies); // не добавится – корзина полна

        System.out.println("\n--- Содержимое корзины ---");
        basket.printBasket();

        System.out.println("\nОбщая стоимость: " + basket.getTotalCost());

        System.out.println("\n--- Поиск ---");
        System.out.println("Поиск 'Молоко': " + basket.containsProduct("Молоко"));
        System.out.println("Поиск 'Колбаса': " + basket.containsProduct("Колбаса"));

        basket.clearBasket();
        System.out.println("\n--- После очистки ---");
        basket.printBasket();

        // ---- Часть 2: демонстрация поиска SearchEngine ----
        System.out.println("\n========== Демонстрация поискового движка ==========");

        // Создаём поисковый движок вместимостью 10
        SearchEngine searchEngine = new SearchEngine(10);

        // Добавляем товары
        searchEngine.add(apple);
        searchEngine.add(bread);
        searchEngine.add(cheese);
        searchEngine.add(butter);
        searchEngine.add(milk);
        searchEngine.add(cookies);

        // Создаём статьи
        Article article1 = new Article("Полезные свойства яблок", "Яблоки богаты витаминами и клетчаткой. Регулярное употребление яблок улучшает пищеварение.");
        Article article2 = new Article("Как выбрать сыр", "Сыр должен иметь приятный запах, без посторонних примесей. Обратите внимание на срок годности.");
        Article article3 = new Article("Молочные продукты в рационе", "Молоко и кисломолочные продукты содержат кальций, необходимый для костей.");
        Article article4 = new Article("Хлеб – всему голова", "Хлеб из цельного зерна полезнее белого. Он богат клетчаткой.");

        // Добавляем статьи в поисковый движок
        searchEngine.add(article1);
        searchEngine.add(article2);
        searchEngine.add(article3);
        searchEngine.add(article4);

        // Поиск по слову "яблоко"
        System.out.println("\nПоиск по запросу 'яблоко':");
        Searchable[] result1 = searchEngine.search("яблоко");
        for (Searchable item : result1) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());
            }
        }

        // Поиск по слову "сыр"
        System.out.println("\nПоиск по запросу 'сыр':");
        Searchable[] result2 = searchEngine.search("сыр");
        for (Searchable item : result2) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());
            }
        }

        // Поиск по слову "молоко"
        System.out.println("\nПоиск по запросу 'молоко':");
        Searchable[] result3 = searchEngine.search("молоко");
        for (Searchable item : result3) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());
            }
        }

        // Поиск по слову "хлеб"
        System.out.println("\nПоиск по запросу 'хлеб':");
        Searchable[] result4 = searchEngine.search("хлеб");
        for (Searchable item : result4) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());
            }
        }

        // Поиск по несуществующему слову
        System.out.println("\nПоиск по запросу 'квас':");
        Searchable[] result5 = searchEngine.search("квас");
        System.out.println("Результат: " + Arrays.toString(result5));
    }
}