package com.example.beans;

public class DebitCard implements Phonepay {

	public DebitCard() {
		System.out.println("DC Obj is created by sping ioc");
	}
	
	public boolean makepayment(Double amount) {
		
		System.out.println("Making payment payment through Debit Card and bill is " + amount);
		return true;
	}

}
