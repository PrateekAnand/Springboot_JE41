package com.javaexpress;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		
		// IOC Container
				ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
				Car car = (Car)context.getBean("car");
				car.drive();
				System.out.println(car);
				
				Car car1 = (Car)context.getBean("car");
				System.out.println(car);
	}

}
