package com.design.pattern.creational.factory;

public class UpiRefundProcessor implements RefundProcessor {

    /**
     * Processes a refund for UPI payments.
     *
     * @param amount the amount to be refunded
     */
    @Override
    public void processRefund(int amount) {
        System.out.println("Processing UPI refund of amount: " + amount);
    }
}
