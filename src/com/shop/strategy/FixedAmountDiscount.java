package com.shop.strategy;

import com.shop.MoneyFormatter;

/**
 * GoF role: ConcreteStrategy. Giảm trực tiếp số tiền cố định khi đơn đạt mức
 * tối thiểu.
 */
public class FixedAmountDiscount implements DiscountStrategy {

    private final long discountAmount;
    private final long minimumOrderAmount;

    public FixedAmountDiscount(long discountAmount, long minimumOrderAmount) {
        this.discountAmount = discountAmount;
        this.minimumOrderAmount = minimumOrderAmount;
    }

    @Override
    public String getName() {
        return "Giam truc tiep " + MoneyFormatter.format(discountAmount)
                + " (don tu " + MoneyFormatter.format(minimumOrderAmount) + ")";
    }

    @Override
    public long calculateDiscount(long amount) {
        if (amount < minimumOrderAmount) {
            return 0;
        }
        return Math.min(discountAmount, amount); // không để số tiền âm
    }
}
