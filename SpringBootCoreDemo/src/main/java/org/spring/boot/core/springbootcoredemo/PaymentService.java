package org.spring.boot.core.springbootcoredemo;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public PaymentService(){
        System.out.println("PaymentService Bean created");
    }
}
