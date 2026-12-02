package com.shop.iterator;

/** GoF role: Aggregate. Tập hợp có khả năng tạo ra Iterator để duyệt chính nó. */
public interface ItemCollection {

    Iterator createIterator();
}
