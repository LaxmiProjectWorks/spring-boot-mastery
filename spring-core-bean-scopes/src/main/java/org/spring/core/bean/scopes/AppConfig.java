package org.spring.core.bean.scopes;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.spring.core.bean.scopes")
public class AppConfig {

    // Though we are creating two beans here manually, IOC container still creates one Bean for OrderService class as we are using @Component annotation
//    @Bean
//    public OrderService getOrderService1(){
//        return new OrderService();
//    }
//
//    @Bean
//    public OrderService getOrderService2(){
//        return new OrderService();
//    }
//
//    @Bean
//    public PaymentService getPaymentService1(){
//        return new PaymentService();
//    }
//
//    @Bean
//    public PaymentService getPaymentService2(){
//        return new PaymentService();
//    }

}
