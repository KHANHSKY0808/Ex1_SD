package com.shop.iterator;

import com.shop.composite.CartItem;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * GoF role: ConcreteAggregate.
 * Danh sách items được giấu kín (private); bên ngoài chỉ duyệt được qua Iterator.
 * Giỏ chứa CartItem nên nhận được cả Product (Leaf) lẫn Combo (Composite).
 */
public class ShoppingCart implements ItemCollection {

    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public long getTotalPrice() {
        long total = 0;
        Iterator iterator = createIterator();
        while (iterator.hasNext()) {
            total += iterator.next().getPrice();
        }
        return total;
    }

    @Override
    public Iterator createIterator() {
        return new CartIterator();
    }

    /**
     * GoF role: ConcreteIterator.
     * Là inner class nên đọc được danh sách private mà không cần ShoppingCart công khai nó.
     */
    private class CartIterator implements Iterator {

        private int position = 0;

        @Override
        public boolean hasNext() {
            return position < items.size();
        }

        @Override
        public CartItem next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Không còn phần tử trong giỏ hàng");
            }
            return items.get(position++);
        }
    }
}
