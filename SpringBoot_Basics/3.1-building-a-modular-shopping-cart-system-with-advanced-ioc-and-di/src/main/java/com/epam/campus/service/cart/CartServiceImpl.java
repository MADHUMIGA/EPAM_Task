package com.epam.campus.service.cart;


import com.epam.campus.factory.PaymentServiceFactory;
import com.epam.campus.service.payment.PaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService{

    private final PaymentService paymentService;

    public CartServiceImpl(
            PaymentServiceFactory factory,
            @Value("${payment.provider}") String provider) {

        this.paymentService = factory.getPaymentService(provider);
    }

    @Override
    public void checkout(double amount) {
        System.out.println("Processing cart checkout...");
        if(amount<=0) throw new IllegalArgumentException("Amount should be greater than zero.");
        paymentService.pay(amount);
    }

}
