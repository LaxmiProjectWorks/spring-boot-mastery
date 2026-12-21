package org.spring.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Spring Circular Dependency Application Started");
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
        OrderService orderService= context.getBean(OrderService.class);
        orderService.orderStatus();
    }
}