package com.design.pattern.creational.factory;

public interface PaymentProcessor {

    /**
     * Processes a payment of the specified amount.
     *
     * @param amount the amount to be processed
     */
    void processPayment(int amount);
}
