package com.shop.strategy;

/** GoF role: Strategy. Thuật toán tính số tiền được giảm. */
public interface DiscountStrategy {

    String getName();

    /** Trả về số tiền được giảm (không phải số tiền sau giảm). */
    long calculateDiscount(long amount);
}
