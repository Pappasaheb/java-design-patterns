package com.design.pattern.creational.factory;

public class PaymentService {

    public PaymentProcessor paymentProcessor;
    public RefundProcessor refundProcessor;

    /**
     * Constructs a PaymentService with the specified PaymentFactory.
     *
     * @param paymentFactory the factory to create payment and refund processors
     */
    public PaymentService(PaymentFactory paymentFactory) {
        this.paymentProcessor = paymentFactory.createPaymentProcessor();
        this.refundProcessor = paymentFactory.createRefundProcessor();
    }

    /**
     * Processes a payment of the specified amount.
     *
     * @param amount the amount to be processed
     */
    public void processPayment(int amount) {
        paymentProcessor.processPayment(amount);
    }

    /**
     * Processes a refund of the specified amount.
     *
     * @param amount the amount to be refunded
     */
    public void processRefund(int amount) {
        refundProcessor.processRefund(amount);
    }
}
