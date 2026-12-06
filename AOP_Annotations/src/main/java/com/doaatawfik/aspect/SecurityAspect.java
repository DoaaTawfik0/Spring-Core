package com.doaatawfik.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Aspect
@Order(1)
@Component
public class SecurityAspect {
    @Before("execution(* com.doaatawfik.service.*.*(..))")
    public void logBefore(@NonNull JoinPoint jp) {
        System.out.println("Security.. Before method: " + jp.getSignature().getName());
    }
}
