package com.doaatawfik;

import com.doaatawfik.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() throws Exception {
        var ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        ctx.close();

//        StudentService service = ctx.getBean(StudentService.class);
//        System.out.println(service.getUtility());

    }
}
