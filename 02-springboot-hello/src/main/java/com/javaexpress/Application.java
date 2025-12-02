package com.javaexpress;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.client.RestTemplate;

import com.javaexpress.service.EmployeeService;

@SpringBootApplication
@ComponentScan(basePackages = {"com","test.bhaskar"})
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		RestTemplate template = context.getBean(RestTemplate.class);
		System.out.println(template);
		
		RestTemplate template1 = context.getBean(RestTemplate.class);
		System.out.println(template1);
	}

	
	/*
	@Bean
	RestTemplate getRestTemplate() {
		System.out.println("getRestTemplate");
		return new RestTemplate();
	}
	*/

    @Bean
    EmployeeService getEmployeeService() {
    	System.out.println("Application.getEmployeeService()");
		return new EmployeeService();
	}

}
