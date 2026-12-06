package com.doaatawfik.handler;

import java.lang.reflect.*;
import java.util.Arrays;

public class LoggingHandler implements InvocationHandler {

    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        System.out.println("Invoking method: " + method.getName());
        System.out.println("Method arguments: " + Arrays.toString(args));

        return method.invoke(target, args);
    }
}
