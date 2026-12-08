package com.github.adiba_banu.Module1_Introductiion;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

//@Component  // signifies to the spring framework will create and manage the object
//@Service
//@Controller
//@Repository
//@RestController
public class PaymentService {
    public void pay(){
        System.out.println("Paying...");
    }


    @PostConstruct
    public void postInit() {
        System.out.println("Test - Before payment");
    }

    @PreDestroy
    public void beforeDestroy() {
        System.out.println("Payment closing...");

    }
}
