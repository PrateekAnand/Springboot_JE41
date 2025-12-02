package com.javaexpress;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.javaexpress.service.PaymentService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ApplicationContext ctx= SpringApplication.run(Application.class, args);
		
		
		PaymentService paymentService =ctx.getBean(PaymentService.class);
		paymentService.makePayment(500);
	}

}
