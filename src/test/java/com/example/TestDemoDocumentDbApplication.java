package com.example;

import org.springframework.boot.SpringApplication;

public class TestDemoDocumentDbApplication {

	public static void main(String[] args) {
		SpringApplication.from(DemoDocumentDbApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
