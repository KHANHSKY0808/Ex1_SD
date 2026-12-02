package com.shop.composite;

import com.shop.MoneyFormatter;

/** GoF role: Leaf. Sản phẩm đơn lẻ, không chứa phần tử con. */
public class Product implements CartItem {

    private final String name;
    private final long price;

    public Product(String name, long price) {
        if (price < 0) {
            throw new IllegalArgumentException("Giá sản phẩm không được âm");
        }
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- " + name + ": " + MoneyFormatter.format(price));
    }
}
