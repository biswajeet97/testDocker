package com.example.demo;

import com.example.demo.service.EmployeeService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements ApplicationRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
	private final EmployeeService service;

	public DemoApplication(EmployeeService service) {
		this.service = service;
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("Hello Docker Application Started");
		System.out.println("Application running on port 8080");
		service.saveAllEmployee();
	}
}
