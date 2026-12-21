package org.spring.core.bean.cycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class CoursePaymentStatus implements ApplicationContextAware
        /*InitializingBean, DisposableBean */
{

    public CoursePaymentStatus(){
        System.out.println("CoursePaymentStatus class bean created");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
       System.out.println("Application Context name: "+applicationContext);
    }

    // For implementing InitializingBean, DisposableBean interfaces
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("CoursePaymentStatus Class afterPropertiesSet() Executed of InitializingBean");
//    }
//
//    @Override
//    public void destroy() throws Exception {
//        System.out.println("CoursePaymentStatus Class destroy() Executed of DisposableBean");
//    }

    @PostConstruct
    public void start(){
        System.out.println("CoursePaymentStatus class postConstruct method is executing.");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("CoursePaymentStatus class preDestroy method is executing.");
    }
}
