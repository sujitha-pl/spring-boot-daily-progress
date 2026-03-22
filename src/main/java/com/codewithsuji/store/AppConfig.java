package com.codewithsuji.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Value("${payment-gateway: stripe}")
    private String payment_gateway;

    @Bean
    public PaymentService stripe(){
        return new StripePayment();
    }

    @Bean
    public PaymentService paypal(){
        return new PaypalPayment();
    }

    @Bean
    public OrderService orderService(){
        if(payment_gateway.equals("stripe")) {
            return new OrderService(stripe());
        }
        return new OrderService(paypal());
    }


}
