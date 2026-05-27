package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.*;

public class ProductBasket {
    private final Map<String, List<Product>> productsMap = new HashMap<>();

    // Добавление продукта
    public void addProduct(Product product) {
        String name = product.getName();
        productsMap.computeIfAbsent(name, k -> new LinkedList<>()).add(product);
    }

    // Общая стоимость всех продуктов в корзине
    public int getTotalCost() {
        int total = 0;
        for (List<Product> productList : productsMap.values()) {
            for (Product p : productList) {
                total += p.getPrice();
            }
        }
        return total;
    }

    // Печать содержимого корзины
    public void printBasket() {
        if (productsMap.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }
        int specialCount = 0;
        for (List<Product> productList : productsMap.values()) {
            for (Product p : productList) {
                System.out.println(p);
                if (p.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    // Проверка наличия продукта по имени
    public boolean containsProduct(String name) {
        return productsMap.containsKey(name);
    }

    // Очистка корзины
    public void clearBasket() {
        productsMap.clear();
    }

    // Удаление всех продуктов с заданным именем
    public List<Product> removeProductsByName(String name) {
        List<Product> removed = productsMap.remove(name);
        return (removed != null) ? removed : new LinkedList<>();
    }
}