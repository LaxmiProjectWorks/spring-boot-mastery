package org.spring.core.bean.cycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;



@Component
public class SBMSCourseAccess implements BeanNameAware
        /*implements InitializingBean, DisposableBean */
{

    public SBMSCourseAccess(){
        System.out.println("SBMSCourseAccess class bean created");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("SBMSCourseAccess Class Bean name: "+name);
    }

    // For implementing InitializingBean, DisposableBean
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("SBMSCourseAccess Class afterPropertiesSet() Executed of InitializingBean");
//    }
//
//    @Override
//    public void destroy() throws Exception {
//        System.out.println("SBMSCourseAccess Class destroy() Executed of DisposableBean");
//    }

    @PostConstruct
    public void start(){
        System.out.println("SBMSCourseAccess class postConstruct method is executing.");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("SBMSCourseAccess class preDestroy method is executing.");
    }
}
