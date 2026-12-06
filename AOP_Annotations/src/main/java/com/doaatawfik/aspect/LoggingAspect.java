package com.doaatawfik.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.doaatawfik.service.*.*(..))")
    public void logBefore(@NonNull JoinPoint jp) {
        System.out.println("Logging.. Before method: " + jp.getSignature().getName());
    }


    @After("execution(* com.doaatawfik.service.*.*(..))")
    public void logAfter(JoinPoint jp) {
        System.out.println("After method: " + " " + jp.getSignature().getName());
    }

    @AfterReturning(value = "execution(* com.doaatawfik.service.*.*(..))",
            returning = "returned"
    )
    public void logAfterReturning(JoinPoint jp, Object returned) {
        System.out.println("After method returning: " + " " + jp.getSignature().getName() + " value: " + returned); // how to get value
    }

    @AfterThrowing(value = "execution(* com.doaatawfik.service.*.*(..))",
            throwing = "e"
    )
    public void logAfterThrowing(JoinPoint jp, IllegalStateException e) {
        System.out.println("After method throw: " + " " + jp.getSignature().getName());
    }

    @Around(value = "execution(* com.doaatawfik.service.*.*(..))")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Around method - before");
        Object o = pjp.proceed();
        System.out.println("Around method - after");
        return o;
    }
}
