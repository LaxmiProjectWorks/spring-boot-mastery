package org.spring.core.bean.scopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentService {

    public PaymentService(){
        System.out.println("PaymentService Bean Created");
    }
}
