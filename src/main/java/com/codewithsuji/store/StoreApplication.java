package com.codewithsuji.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {
	public static void main(String[] args) {
   		ConfigurableApplicationContext context =  SpringApplication.run(StoreApplication.class, args);
//		   var resource = context.getBean(HeavyResource.class);
//		var orderService = context.getBean(OrderService.class);
//		orderService.placeOrder();
//		context.close();
//	var userService = context.getBean(UserService.class);
//	    userService.registerUser(new User(1L,"suji@gmial.com","sujitha","helloworld"));
	}
}
