package com.example.question1_library_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages ="com.example")
public class Question1LibraryApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Question1LibraryApiApplication.class, args);
	}

}
