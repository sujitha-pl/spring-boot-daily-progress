package com.codewithsuji.store;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("stripe")
public class StripePayment implements PaymentService{
    public void processPayment(double amount){
        System.out.println("Stripe");
        System.out.println("Amount: "+amount);
    }
}
