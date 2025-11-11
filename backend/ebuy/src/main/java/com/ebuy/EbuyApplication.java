package com.ebuy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EbuyApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbuyApplication.class, args);
	}

}