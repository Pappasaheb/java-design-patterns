package com.design.pattern.creational.factory;

public interface PaymentFactory {

     PaymentProcessor createPaymentProcessor();
     RefundProcessor createRefundProcessor();
}
