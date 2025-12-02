package com.javaexpress.service;

import org.springframework.stereotype.Component;

@Component
public class CreditCardPayment implements PaymentProcessor{

	public CreditCardPayment() {
		System.out.println("CreditCardPayment Default Constructor");
	}
	
	@Override
	public void pay(double amount) {
		System.out.println("Paid "+amount+" using credit card");
	}

	
}
