package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.dto.User;

@SpringBootApplication
public class LombokDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(LombokDemoApplication.class, args);
		User user = new User(24);
		User user1 = new User(24);

		System.out.println(user.getAge());
		System.out.println(user.getName());
		System.out.println(user);
		System.out.println(user.equals(user1));
		
		System.out.println(user==user1);


	}

}
