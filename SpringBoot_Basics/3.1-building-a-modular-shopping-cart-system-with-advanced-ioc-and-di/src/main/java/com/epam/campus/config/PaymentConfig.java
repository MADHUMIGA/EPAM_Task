package com.epam.campus.config;

import com.epam.campus.service.payment.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class PaymentConfig {



    // Conditional bean loading based on property
    @Bean("creditCard")
    @ConditionalOnProperty(name = "payment.provider", havingValue = "creditCard")
    public PaymentService creditCardPaymentService() {
        return new CreditCardPaymentService();
    }

    @Bean("upi")
    @ConditionalOnProperty(name = "payment.provider", havingValue = "upi")
    public PaymentService upiPaymentService() {
        return new UpiPaymentService();
    }

    @Bean("paypal")
    @ConditionalOnProperty(name = "payment.provider", havingValue = "paypal")
    public PaymentService paypalPaymentService() {
        return new PaypalPaymentService();
    }

    // Profile-based bean
    @Bean("mock")
    @Profile("dev")
    @ConditionalOnProperty(name = "payment.provider", havingValue = "mock", matchIfMissing = false)
    public PaymentService mockPaymentService() {
        return new MockPaymentService();
    }
}
