package com.design.pattern.creational.factory;

public class Application {

   /**
     * The main method serves as the entry point for the application.
     * It demonstrates the use of the Factory design pattern to create payment and refund processors.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        PaymentFactory paymentFactory = new UpiFactory();

        PaymentService paymentService = new PaymentService(paymentFactory);
        paymentService.processPayment(100);
        paymentService.processRefund(50);
    }
}
