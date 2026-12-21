package org.spring.core.bean.initialization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService){
        this.paymentService= paymentService;
        System.out.println("OrderService Bean Created");
    }

    public void orderStatus(){
        paymentService.paymentStatus();
        System.out.println("Order is placed");
    }

    public void orderDetails(){
        System.out.println("Order Details");
    }

}
