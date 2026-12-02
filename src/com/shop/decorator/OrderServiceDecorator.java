package com.shop.decorator;

/**
 * GoF role: Decorator.
 * Vừa LÀ một Order (implements) vừa CÓ một Order (field wrappedOrder),
 * nên có thể bọc nhiều lớp lồng nhau.
 */
public abstract class OrderServiceDecorator implements Order {

    protected final Order wrappedOrder;

    protected OrderServiceDecorator(Order wrappedOrder) {
        this.wrappedOrder = wrappedOrder;
    }

    protected abstract String getServiceName();

    protected abstract long getServiceFee();

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription() + " + " + getServiceName();
    }

    @Override
    public long getCost() {
        return wrappedOrder.getCost() + getServiceFee();
    }
}
