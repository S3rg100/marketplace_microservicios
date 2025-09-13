package com.example.Services_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServicesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServicesServiceApplication.class, args);
	}

}
