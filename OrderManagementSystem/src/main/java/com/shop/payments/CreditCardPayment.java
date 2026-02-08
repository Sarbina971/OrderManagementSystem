package com.shop.payments;

public class CreditCardPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment: $" + amount);
    }
}
