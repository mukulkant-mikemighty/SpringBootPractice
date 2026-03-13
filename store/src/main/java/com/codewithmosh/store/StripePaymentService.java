package com.codewithmosh.store;


public class StripePaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.err.println("STRIPE");
        System.err.println("Amount: " + amount);
        System.out.println("Processing payment with Stripe...");
    }
}
