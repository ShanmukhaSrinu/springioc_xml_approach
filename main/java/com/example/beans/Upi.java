package com.example.beans;

public class Upi implements Phonepay {

	public Upi() {
		System.out.println("Upi Obj is created by sping ioc");
	}

	public boolean makepayment(Double amount) {
		System.out.println("Making payment payment through Upi and bill is " + amount);
		return true;
	}

}
