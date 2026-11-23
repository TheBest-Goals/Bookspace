package com.example.bookspace;

import org.springframework.boot.SpringApplication;

public class TestBookspaceApplication {

	public static void main(String[] args) {
		SpringApplication.from(BookspaceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
