package com.shop.decorator;

/** GoF role: ConcreteDecorator. Dịch vụ: Gói quà tặng. */
public class GiftWrapDecorator extends OrderServiceDecorator {

    private static final long FEE = 20_000;

    public GiftWrapDecorator(Order wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    protected String getServiceName() {
        return "Gói quà tặng";
    }

    @Override
    protected long getServiceFee() {
        return FEE;
    }
}
