package com.design.pattern.creational.factory;

public class CreditCardFactory implements PaymentFactory {

    /**
     * Creates a payment processor for credit card payments.
     *
     * @return an instance of CreditCardPaymentProcessor
     */
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new CreditCardPaymentProcessor();
    }

    /**
     * Creates a refund processor for credit card refunds.
     *
     * @return an instance of CreditCardRefundProcessor
     */
    @Override
    public RefundProcessor createRefundProcessor() {
        return new CreditCardRefundProcessor();
    }
}
