package com.springbootrestapi.CRUD_student;


	import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;
	import org.springframework.context.annotation.ComponentScan;



	@SpringBootApplication
	@ComponentScan(basePackages= {"com.springbootrestapi.CRUD_student","controller","model"})
	public class App {
	    public static void main(String[] args) {
	        System.out.println("spring boot application started!");
	        SpringApplication.run(App.class, args);
	    }
	}


