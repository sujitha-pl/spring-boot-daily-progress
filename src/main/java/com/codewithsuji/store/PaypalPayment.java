package com.codewithsuji.store;

import org.springframework.stereotype.Service;

//@Service("paypal")
public class PaypalPayment implements PaymentService {
    public void processPayment(double amount){
        System.out.println("Paypal");
        System.out.println("Amount: "+amount);
    }
}
