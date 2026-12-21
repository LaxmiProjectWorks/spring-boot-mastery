package org.spring.core.bean.scopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class A {

    //Before creating class A object spring creates the dependencies beans according to their bean scopes
    private OrderService orderService;
    private PaymentService paymentService;

    public A(OrderService orderService,PaymentService paymentService){
        System.out.println("Class A bean created");
        this.orderService = orderService;
        this.paymentService = paymentService;
    }
}
