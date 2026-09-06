package com.design.pattern.creational.factory;

public class UpiFactory implements PaymentFactory {

    /**
     * Creates a payment processor for UPI payments.
     *
     * @return an instance of UpiPaymentProcessor
     */
    @Override
     public PaymentProcessor createPaymentProcessor() {
        return new UpiPaymentProcessor();
    }

    /**
     * Creates a refund processor for UPI refunds.
     *
     * @return an instance of UpiRefundProcessor
     */
    @Override
    public RefundProcessor createRefundProcessor() {
        return new UpiRefundProcessor();
    }

}
