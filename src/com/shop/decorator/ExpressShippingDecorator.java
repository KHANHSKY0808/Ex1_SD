package com.shop.decorator;

/** GoF role: ConcreteDecorator. Dịch vụ: Giao hàng hỏa tốc. */
public class ExpressShippingDecorator extends OrderServiceDecorator {

    private static final long FEE = 30_000;

    public ExpressShippingDecorator(Order wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    protected String getServiceName() {
        return "Giao hàng hỏa tốc";
    }

    @Override
    protected long getServiceFee() {
        return FEE;
    }
}
