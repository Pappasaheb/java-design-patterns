package com.design.pattern.creational.factory;

public class CreditCardPaymentProcessor implements PaymentProcessor {

    /**
     * Processes the payment using credit card.
     *
     * @param amount The amount to be processed.
     */
    @Override
    public void processPayment(int amount) {
        System.out.println("Processing credit card payment of amount: " + amount);
    }
}
