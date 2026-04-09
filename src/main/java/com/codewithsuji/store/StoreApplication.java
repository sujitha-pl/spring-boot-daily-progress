package com.codewithsuji.store;

import com.codewithsuji.store.repositories.UserRepository;
import com.codewithsuji.store.services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {
	public static void main(String[] args) {
   		ApplicationContext context =  SpringApplication.run(StoreApplication.class, args);
		var service = context.getBean(UserService.class);
		//repository.findAll().forEach(u -> System.out.println(u.getEmail()));
		service.fetchProductsByCriteria();

	}
}
