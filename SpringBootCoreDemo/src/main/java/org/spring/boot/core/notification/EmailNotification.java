package org.spring.boot.core.notification;

public class EmailNotification
{
    public EmailNotification(){
        System.out.println("EmailNotification Bean created");
    }

    public void sendEmail(){
        System.out.println("EmailNotification has been sent to the customer");
    }
}
