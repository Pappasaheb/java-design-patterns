package com.design.pattern.creational.factory;

public class NetBankingPaymentProcessor implements PaymentProcessor {

    /**
     * Processes the payment using Net Banking.
     *
     * @param amount The amount to be processed.
     */
    @Override
    public void processPayment(int amount) {
        System.out.println("Processing Net Banking payment of amount: " + amount);
    }
}
