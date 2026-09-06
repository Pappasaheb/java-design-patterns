package com.design.pattern.creational.factory;

public class NetBankingFactory implements PaymentFactory {

    /**
     * Creates a payment processor for net banking payments.
     *
     * @return a PaymentProcessor instance for net banking payments
     */
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new NetBankingPaymentProcessor();
    }

    /**
     * Creates a refund processor for net banking refunds.
     *
     * @return a RefundProcessor instance for net banking refunds
     */
    @Override
    public RefundProcessor createRefundProcessor() {
        return new NetBankingRefundProcessor();
    }
}
