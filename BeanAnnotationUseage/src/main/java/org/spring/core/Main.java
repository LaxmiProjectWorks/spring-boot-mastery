package org.spring.core;

import org.spring.test.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
        Sample sample= context.getBean("sample",Sample.class);
        sample.firstSample();
        Test test= context.getBean(Test.class);
        test.test();

        Class<Sample> cls= Sample.class;
        System.out.println(cls.getName());
        Method[] methods = cls.getDeclaredMethods();
        Constructor<?>[] constructors = cls.getDeclaredConstructors();
        Field[] fields = cls.getDeclaredFields();
        System.out.println(methods.toString()+"\n"+constructors+"\n"+fields);
    }
}