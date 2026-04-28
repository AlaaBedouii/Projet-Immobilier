package com.fst.immobilier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.fst.immobilier")
public class ImmobilierApplication {

	public static void main(String[] args) {
		SpringApplication.run(ImmobilierApplication.class, args);
	
	}

}
