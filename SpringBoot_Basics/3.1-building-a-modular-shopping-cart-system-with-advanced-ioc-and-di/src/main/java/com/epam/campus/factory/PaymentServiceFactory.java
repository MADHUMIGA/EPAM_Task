package com.epam.campus.factory;

import com.epam.campus.service.payment.PaymentService;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentServiceFactory {

    private final Map<String, PaymentService> paymentServices;

    public PaymentServiceFactory(Map<String, PaymentService> paymentServices) {
        this.paymentServices = paymentServices;
    }

    public PaymentService getPaymentService(String provider) {
        PaymentService service = paymentServices.get(provider);

        if (service == null) {
            throw new IllegalArgumentException("Invalid payment provider: " + provider);
        }

        return service;
    }
}