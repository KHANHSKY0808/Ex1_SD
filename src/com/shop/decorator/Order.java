package com.shop.decorator;

/** GoF role: Component (Decorator). Đơn hàng có mô tả và chi phí. */
public interface Order {

    String getDescription();

    long getCost();
}
