package com.github.adiba_banu.Module1_Introductiion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
    @Autowired // tells the spring framework to inject this object if its have it
	PaymentService paymentService1;

	@Autowired
	PaymentService paymentService2;

	public static void main(String[] args) {

		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {     // executed by spring framework on our behalf when all the initialization and all beans are created, once the application is ready, its going to run  runs all the command line runners that it has
		System.out.println(paymentService1 == paymentService2);   // by default beans are singleton
		paymentService1.pay();
		paymentService2.pay();
	}
}
