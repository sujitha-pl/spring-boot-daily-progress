package com.codewithsuji.store;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.stereotype.Service;

//@Service
public class OrderService {

    private PaymentService paymentService;

    @PostConstruct
    public void init(){
        System.out.println("Orderservice postConstructor");
    }

    @PreDestroy
    public void cleanup(){
        System.out.println("orderService preDestroy");
    }
    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
        System.out.println("orderservice is created");
    }
    public void placeOrder(){

        paymentService.processPayment(10);
    }
}
