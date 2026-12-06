package com.doaatawfik.advice;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class AroundAdvice implements MethodInterceptor {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {

        Object object = null;
        System.out.println("Around advice before method execution");
        try {
            object = invocation.proceed();
            return object;
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Around advice After method execution");
        }

        return object;
    }
}
