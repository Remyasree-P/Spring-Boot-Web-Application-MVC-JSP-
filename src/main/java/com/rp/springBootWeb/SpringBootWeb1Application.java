package com.rp.springBootWeb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootWeb1Application {

	public static void main(String[] args) {
		System.out.println("Application Started");
		SpringApplication.run(SpringBootWeb1Application.class, args);
		System.out.println("Application Ended");
	}
}
