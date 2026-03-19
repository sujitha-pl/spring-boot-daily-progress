package com.codewithsuji.store;

public class StripePayment implements PaymentService{
    public void processPayment(double amount){
        System.out.println("Stripe");
        System.out.println("Amount: "+amount);
    }
}
