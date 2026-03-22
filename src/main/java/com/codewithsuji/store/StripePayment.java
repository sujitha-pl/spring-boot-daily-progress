package com.codewithsuji.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.awt.*;

//@Service("stripe")
public class StripePayment implements PaymentService{
    @Value("${stripe.apiUrl}")
    private String apiUrl;

    @Value("${stripe.enabled}")
    private boolean enabled;

    public void processPayment(double amount){
        System.out.println("Stripe");
        System.out.println("apiUrl: "+apiUrl);
        System.out.println("enabled: "+enabled);
        System.out.println("Amount: "+amount);
    }
}
