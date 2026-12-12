package com.agroflow.irrigation.platform.u202314216;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class U202314216Application {

	public static void main(String[] args) {
		SpringApplication.run(U202314216Application.class, args);
	}

}