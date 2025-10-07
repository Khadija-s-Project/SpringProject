package com.revature1;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void makePayment(double amount) {
        System.out.println("Payment of $" + amount + " has been processed.");
    }
}