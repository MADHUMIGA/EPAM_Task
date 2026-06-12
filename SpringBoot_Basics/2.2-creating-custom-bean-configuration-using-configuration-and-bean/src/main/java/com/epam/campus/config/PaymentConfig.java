package com.epam.campus.config;

import com.epam.campus.service.PaymentService;
import com.epam.campus.service.RazorpayPaymentService;
import com.epam.campus.service.StripePaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Value("${payment.provider}")
    private String provider;

    @Bean
    public PaymentService paymentService(){
        if("stripe".equalsIgnoreCase(provider))
        return new StripePaymentService();
        else return new RazorpayPaymentService();
    }
}
