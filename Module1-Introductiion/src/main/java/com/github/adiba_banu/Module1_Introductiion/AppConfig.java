package com.github.adiba_banu.Module1_Introductiion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    PaymentService paymentService() {
        // can define some more logic before bean is created and more control of how bean should be created
        return new PaymentService();
    }

}
