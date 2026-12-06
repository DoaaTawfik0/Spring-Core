package com.doaatawfik.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
public class CachingAspect {

    private final Map<String, Object> cacheMap = new ConcurrentHashMap<>();

    @Around(value = "@annotation(com.doaatawfik.annotation.Cacheable)")
    public Object cache(ProceedingJoinPoint pjp) throws Throwable {
        Object object = pjp.getArgs()[0];
        String id = object.toString();
        if (cacheMap.containsKey(id)) {
            System.out.println("Cache hit for id: " + id);
            return cacheMap.get(id);
        }

        Object result = pjp.proceed();
        cacheMap.put(id, result);
        return result;
    }

}
