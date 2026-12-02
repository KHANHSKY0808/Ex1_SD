package com.shop.composite;

/**
 * GoF role: Component.
 * Giao diện chung cho cả sản phẩm lẻ (Leaf) và combo (Composite),
 * giúp client tính giá một cách thống nhất.
 */
public interface CartItem {

    String getName();

    long getPrice();

    /** In thông tin phần tử, indent dùng để thể hiện cấp lồng nhau. */
    void display(String indent);
}
