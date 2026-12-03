package com.doaatawfik;

import com.doaatawfik.config.AppConfig;
import com.doaatawfik.service.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

//        StudentService service = ctx.getBean(StudentService.class);
//        System.out.println(service.getUtility());

    }
}
