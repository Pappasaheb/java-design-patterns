package com.design.pattern.creational.factory;

public class CreditCardRefundProcessor implements RefundProcessor {

    /**
     * Processes a refund for a credit card payment.
     *
     * @param amount the amount to be refunded
     */
    @Override
    public void processRefund(int amount) {
        System.out.println("Processing credit card refund of amount: " + amount);
    }
}
