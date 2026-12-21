package org.spring.core;

import org.spring.test.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.spring.core")
public class AppConfig {

    @Bean
    public Test getTestBean(){
        return new Test();
    }
}
