package org.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService
{
    private PaymentService paymentService;

//    We will get BeanCurrentlyInCreationException due to Circular Dependency
    /*public OrderService(PaymentService paymentService){
       this.paymentService= paymentService;
   }*/

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void orderStatus(){
        paymentService.paymentStatus();
        System.out.println("Order Placed");
        orderDetails();
    }

    public void orderDetails(){
        System.out.println("Order Details");
    }
}
