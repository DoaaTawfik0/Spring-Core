package com.doaatawfik;

import com.doaatawfik.handler.LoggingHandler;
import com.doaatawfik.service.NotificationServiceImpl;
import com.doaatawfik.service.interfaces.NotificationService;

import java.lang.reflect.Proxy;

public class Main {
    static void main() {


        NotificationService target = new NotificationServiceImpl();

        NotificationService proxy = (NotificationService) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),
                target.getClass().getInterfaces(),
                new LoggingHandler(target)
        );

        proxy.sendEmail("Doaa", "'Welcome to the world of AOP!'");

        System.out.println("------------------------------------------");
        proxy.sendSms("Roaa", "'Welcome to the world of AOP!'");
    }
}
