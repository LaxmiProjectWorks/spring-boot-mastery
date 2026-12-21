package org.spring.boot.core.springbootcoredemo;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    public OrderService(){
        System.out.println("OrderService Bean created");
    }
}
