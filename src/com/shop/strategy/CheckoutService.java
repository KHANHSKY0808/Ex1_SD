package com.shop.strategy;

import com.shop.decorator.Order;

/**
 * GoF role: Context (Strategy).
 * Giữ tham chiếu tới một DiscountStrategy, có thể đổi lúc runtime qua setter.
 */
public class CheckoutService {

    private DiscountStrategy discountStrategy;

    public CheckoutService() {
        this(new NoDiscount());
    }

    public CheckoutService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public long calculateFinalAmount(Order order) {
        long cost = order.getCost();
        return cost - discountStrategy.calculateDiscount(cost);
    }
}
