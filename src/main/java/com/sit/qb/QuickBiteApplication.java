package com.sit.qb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QuickBiteApplication {

	public static void main(String[] args) {
		System.out.println("Starting");
//		System.out.println("s");
		SpringApplication.run(QuickBiteApplication.class, args);
		System.out.println("App Started!");
	}

}
