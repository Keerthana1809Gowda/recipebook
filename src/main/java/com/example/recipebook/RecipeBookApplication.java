package com.example.recipebook;

import com.example.recipebook.service.ImageStorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RecipeBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecipeBookApplication.class, args);
	}

	@Bean
	CommandLineRunner init(ImageStorageService storageService) {
		return (args) -> {
			storageService.init();
		};
	}
}