package com.example.beans;

public class PaymentProcess {

	private Phonepay pay;
	public PaymentProcess() {
		System.out.println("PP Obj is created by sping ioc");
	}
	
	//setter injection
	public void setPay(Phonepay pay) {
		this.pay = pay;
	}
	
	public void processPayment(Double amount) {
	boolean status=	pay.makepayment(amount);
	
	if(status) {
		System.out.println("Payment success");
	}
	else {
		System.out.println("Payment failed");
	}
	}
}
