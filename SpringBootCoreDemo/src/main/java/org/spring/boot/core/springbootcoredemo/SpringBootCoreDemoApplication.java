package org.spring.boot.core.springbootcoredemo;

import org.spring.boot.core.notification.EmailNotification;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages="org.spring.boot.core")
public class SpringBootCoreDemoApplication {

    public static void main(String[] args) {
        System.out.println("Spring Boot Core Demo Application Started");
        ApplicationContext context= SpringApplication.run(SpringBootCoreDemoApplication.class, args);
        EmailNotification emailNotification= context.getBean(EmailNotification.class);
        emailNotification.sendEmail();
    }

     @Bean
    public EmailNotification getEmailNotification(){
        return new EmailNotification();
     }
}