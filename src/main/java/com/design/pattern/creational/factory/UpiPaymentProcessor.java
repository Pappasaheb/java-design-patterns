package com.design.pattern.creational.factory;

public class UpiPaymentProcessor implements PaymentProcessor {

    /**
     * Processes a UPI payment of the specified amount.
     *
     * @param amount the amount to be processed
     */
    @Override
    public void processPayment(int amount) {
        System.out.println("Processing UPI payment of amount: " + amount);
    }
}
