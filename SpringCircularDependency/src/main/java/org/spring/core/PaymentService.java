package org.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService
{
    private OrderService orderService;

    //    We will get BeanCurrentlyInCreationException due to Circular Dependency
//    public PaymentService(){
//        System.out.println("PaymentService constructor executed");
//        this.orderService= new OrderService();
//    }

    @Autowired
    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void paymentStatus(){
        System.out.println("Payment Successful");
    }
}
