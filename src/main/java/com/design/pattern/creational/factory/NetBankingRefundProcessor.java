package com.design.pattern.creational.factory;

public class NetBankingRefundProcessor implements RefundProcessor {

    /**
     * Processes a refund using net banking.
     *
     * @param amount the amount to be refunded
     */
    @Override
    public void processRefund(int amount) {
        System.out.println("Processing net banking refund of amount: " + amount);
    }
}
