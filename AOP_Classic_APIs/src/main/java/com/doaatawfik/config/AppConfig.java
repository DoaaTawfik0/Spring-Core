package com.doaatawfik.config;

import com.doaatawfik.advice.AfterReturnAdvice;
import com.doaatawfik.advice.AroundAdvice;
import com.doaatawfik.advice.BeforeAdvice;
import com.doaatawfik.advice.ThrowAdvice;
import com.doaatawfik.service.service.impl.InventoryServiceImpl;
import org.aopalliance.intercept.MethodInterceptor;
import org.springframework.aop.AfterReturningAdvice;
import org.springframework.aop.MethodBeforeAdvice;
import org.springframework.aop.ThrowsAdvice;
import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public InventoryServiceImpl inventoryServiceTarget() {
        return new InventoryServiceImpl();
    }

    @Bean
    public MethodBeforeAdvice loggingBeforeAdvice() {
        return new BeforeAdvice();
    }

    @Bean
    public AfterReturningAdvice loggingAfterReturningAdvice() {
        return new AfterReturnAdvice();
    }

    @Bean
    public ThrowsAdvice loggingThrowAdvice() {
        return new ThrowAdvice();
    }

    @Bean
    public MethodInterceptor loggingAroundAdvice() {
        return new AroundAdvice();
    }

    @Bean
    public ProxyFactoryBean inventoryService() {
        ProxyFactoryBean factory = new ProxyFactoryBean();
        factory.setTarget(inventoryServiceTarget());
        factory.setInterceptorNames(
                "loggingBeforeAdvice"
//                , "loggingAfterReturningAdvice"
//                , "loggingThrowAdvice"
//                , "loggingAroundAdvice"
        );
        return factory;

    }

}
