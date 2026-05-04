package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;

public class FixPriceProduct extends Product {
    private static final int FIX_PRICE = 99; // фиксированная цена (пример)

    public FixPriceProduct(String name) {
        super(name);
    }

    @Override
    public int getPrice() {
        return FIX_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true; // fix-price товар – специальный
    }

    @Override
    public String toString() {
        return getName() + ": Фиксированная цена " + FIX_PRICE;
    }
}
