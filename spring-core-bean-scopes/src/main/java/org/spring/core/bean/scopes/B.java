package org.spring.core.bean.scopes;

import org.springframework.stereotype.Component;

@Component
public class B {

    //Before creating class A object spring creates the dependencies beans according to their bean scopes
    private OrderService orderService;
    private PaymentService paymentService;

    public B(OrderService orderService,PaymentService paymentService){
        System.out.println("Class B bean created");
        this.orderService = orderService;
        this.paymentService = paymentService;
    }
}
