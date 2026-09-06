package com.design.pattern.creational.factory;

public interface RefundProcessor {

     /**
      * Processes a refund for the specified amount.
      *
      * @param amount the amount to be refunded
      */
     void processRefund(int amount);
}
