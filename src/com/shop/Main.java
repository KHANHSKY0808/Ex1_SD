package com.shop;

import com.shop.composite.CartItem;
import com.shop.composite.Combo;
import com.shop.composite.Product;
import com.shop.decorator.BasicOrder;
import com.shop.decorator.ExpressShippingDecorator;
import com.shop.decorator.GiftWrapDecorator;
import com.shop.decorator.Order;
import com.shop.iterator.Iterator;
import com.shop.iterator.ShoppingCart;
import com.shop.strategy.CheckoutService;
import com.shop.strategy.FixedAmountDiscount;
import com.shop.strategy.PercentageDiscount;

/** Client: mô phỏng kịch bản kiểm thử của đề bài. */
public class Main {

    public static void main(String[] args) {
        // 1. Tạo 2 sản phẩm lẻ
        CartItem designPatternsBook = new Product("Sách Design Patterns", 300_000);
        CartItem signingPen = new Product("Bút ký", 50_000);

        // 2. Tạo Combo Sinh Viên (Composite)
        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400_000));
        studentCombo.add(new Product("Chuột", 200_000));

        // 3. Thêm vào giỏ và duyệt bằng Iterator
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(designPatternsBook);
        cart.addItem(signingPen);
        cart.addItem(studentCombo);

        System.out.println("===== CHI TIẾT GIỎ HÀNG =====");
        Iterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            iterator.next().display("");
        }
        System.out.println("Tổng tiền gốc: " + MoneyFormatter.format(cart.getTotalPrice()));

        // 4. Bọc dịch vụ bổ sung bằng Decorator
        Order order = new BasicOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressShippingDecorator(order);

        System.out.println();
        System.out.println("===== DỊCH VỤ BỔ SUNG =====");
        System.out.println(order.getDescription());
        System.out.println("Tổng sau dịch vụ: " + MoneyFormatter.format(order.getCost()));

        // 5. Áp dụng Strategy giảm giá, đổi chiến lược lúc runtime
        CheckoutService checkout = new CheckoutService(new PercentageDiscount(10));
        printPayment(checkout, order);

        checkout.setDiscountStrategy(new FixedAmountDiscount(150_000, 500_000));
        printPayment(checkout, order);
    }

    private static void printPayment(CheckoutService checkout, Order order) {
        System.out.println();
        System.out.println("===== THANH TOÁN: " + checkout.getDiscountStrategy().getName() + " =====");
        System.out.println("Số tiền thanh toán: " + MoneyFormatter.format(checkout.calculateFinalAmount(order)));
    }
}
