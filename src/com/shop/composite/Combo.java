package com.shop.composite;

import com.shop.MoneyFormatter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * GoF role: Composite.
 * Gói combo chứa nhiều CartItem (có thể là Product hoặc Combo khác).
 * Giá được tính đệ quy bằng cách cộng giá của các phần tử con.
 */
public class Combo implements CartItem {

    private final String name;
    private final List<CartItem> children = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(CartItem item) {
        children.add(item);
    }

    public void remove(CartItem item) {
        children.remove(item);
    }

    public List<CartItem> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (CartItem child : children) {
            total += child.getPrice(); // đệ quy: child có thể là Combo
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+ " + name + ": " + MoneyFormatter.format(getPrice()));
        for (CartItem child : children) {
            child.display(indent + "    ");
        }
    }
}
