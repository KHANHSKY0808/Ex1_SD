package com.shop.iterator;

import com.shop.composite.CartItem;

/** GoF role: Iterator. Giao diện duyệt tuần tự, không làm lộ cấu trúc lưu trữ bên trong. */
public interface Iterator {

    boolean hasNext();

    CartItem next();
}
