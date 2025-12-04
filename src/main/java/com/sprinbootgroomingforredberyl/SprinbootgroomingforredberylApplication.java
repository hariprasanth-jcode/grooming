package com.sprinbootgroomingforredberyl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;

@SpringBootApplication
public class SprinbootgroomingforredberylApplication {

	public static void main(String[] args) {
		SpringApplication.run(SprinbootgroomingforredberylApplication.class, args);
	}

	@Bean
	public OpenAPI getOpenAPI() {
		return new OpenAPI();
	}
}
