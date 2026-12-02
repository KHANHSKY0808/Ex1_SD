package com.shop.strategy;

/** GoF role: ConcreteStrategy. Không giảm giá. */
public class NoDiscount implements DiscountStrategy {

    @Override
    public String getName() {
        return "Khong giam gia";
    }

    @Override
    public long calculateDiscount(long amount) {
        return 0;
    }
}
