package com.shop.decorator;

/** GoF role: ConcreteDecorator. Dịch vụ: Bảo hiểm rơi vỡ. */
public class FragileInsuranceDecorator extends OrderServiceDecorator {

    private static final long FEE = 50_000;

    public FragileInsuranceDecorator(Order wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    protected String getServiceName() {
        return "Fragile Insurance";
    }

    @Override
    protected long getServiceFee() {
        return FEE;
    }
}
