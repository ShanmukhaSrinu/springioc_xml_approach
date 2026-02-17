package com.example.beans;

public class CreditCard implements Phonepay {

	// sping ioc will create object for me,so whenever object created then constructor will be invoked then we can here
	public CreditCard() {
		System.out.println("CC Obj is created by sping ioc");
	}
	
	public boolean makepayment(Double amount) {
		
		System.out.println("Making payment payment through Credit Card and bill is " + amount);
		return true;
	}

}
