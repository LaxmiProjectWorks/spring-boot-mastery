package org.spring.core.bean.initialization;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentService {

    private OrderService orderService;

    public PaymentService(OrderService orderService){
        System.out.println("PaymentService Bean Created");
        this.orderService= orderService;
    }

    public void paymentStatus(){
        System.out.println("Payment is successful");
        orderService.orderDetails();
    }
}
