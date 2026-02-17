package com.example.beans;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class LaunchApp1 {

	public static void main(String[] args) {
		
//		 after spring 6.0 it is deprecieted
//		Resource res=new ClassPathResource("Beans.xml");
//		BeanFactory factory=new XmlBeanFactory(res);
//		factory.getBean("credit",CreditCard.class);
		
		// current approach after 5.2 version
		ApplicationContext context=new ClassPathXmlApplicationContext("Beans.xml");
	PaymentProcess PP=	context.getBean("PP",PaymentProcess.class);
	PP.processPayment(100.5);
	}

}
