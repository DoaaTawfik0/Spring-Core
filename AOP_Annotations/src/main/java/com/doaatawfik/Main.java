package com.doaatawfik;

import com.doaatawfik.config.AppConfig;
import com.doaatawfik.service.InventoryService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        InventoryService service = ctx.getBean(InventoryService.class);

        System.out.println(service.getClass());
        service.reserveStock("123", 180);
    }
}
