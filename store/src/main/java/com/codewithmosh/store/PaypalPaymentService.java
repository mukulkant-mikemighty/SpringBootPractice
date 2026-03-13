package com.codewithmosh.store;

import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.err.println("PAYPAL");
        System.err.println("Amount: " + amount);
        System.out.println("Processing payment with PayPal...");
    }


}
