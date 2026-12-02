package com.shop.strategy;

/** GoF role: ConcreteStrategy. Giảm theo phần trăm. */
public class PercentageDiscount implements DiscountStrategy {

    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Phan tram giam phai trong khoang 0..100");
        }
        this.percent = percent;
    }

    @Override
    public String getName() {
        return "Giam " + percent + "%";
    }

    @Override
    public long calculateDiscount(long amount) {
        return amount * percent / 100;
    }
}
