package org.spring.boot.core.notification;

import org.springframework.stereotype.Component;

@Component
public class WhatsappNotification {
    public WhatsappNotification(){
        System.out.println("WhatsappNotification bean created");
    }
}
