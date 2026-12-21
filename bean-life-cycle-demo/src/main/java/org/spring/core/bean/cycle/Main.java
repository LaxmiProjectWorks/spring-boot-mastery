package org.spring.core.bean.cycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("***Bean Lifecycle Application Started***");
        AnnotationConfigApplicationContext  context= new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("IoC Container is about to close");
        context.close();
    }
}