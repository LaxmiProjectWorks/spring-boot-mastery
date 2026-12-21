package org.spring.core.bean.scopes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============Spring Core Bean Scopes Application Started===============");
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Singleton Beanscope
        OrderService order1=  context.getBean(OrderService.class);
        OrderService order2=  context.getBean(OrderService.class);
        System.out.println("Is OrderService Bean Singleton: "+(order1==order2));

        // Prototype Beanscope
        PaymentService payment1 = context.getBean(PaymentService.class);
        PaymentService payment2 = context.getBean(PaymentService.class);
        System.out.println("Is PaymentService Bean Singleton: "+(payment1==payment2));
    }
}