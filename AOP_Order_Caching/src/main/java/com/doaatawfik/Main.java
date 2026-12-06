package com.doaatawfik;

import com.doaatawfik.config.AppConfig;
import com.doaatawfik.model.Order;
import com.doaatawfik.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService service = ctx.getBean(OrderService.class);

        System.out.println(service.getClass());

        Order order1 = service.getOrder("123");
        System.out.println(order1);

        Order order2 = service.getOrder("123");
        System.out.println(order2);
    }
}
