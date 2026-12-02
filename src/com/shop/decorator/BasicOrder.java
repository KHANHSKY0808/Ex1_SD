package com.shop.decorator;

import com.shop.iterator.ShoppingCart;

/** GoF role: ConcreteComponent. Đơn hàng gốc, chi phí lấy từ tổng giỏ hàng. */
public class BasicOrder implements Order {

    private final ShoppingCart cart;

    public BasicOrder(ShoppingCart cart) {
        this.cart = cart;
    }

    @Override
    public String getDescription() {
        return "Basic Order";
    }

    @Override
    public long getCost() {
        return cart.getTotalPrice();
    }
}
