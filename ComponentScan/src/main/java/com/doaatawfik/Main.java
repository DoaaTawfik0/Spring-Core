package com.doaatawfik;

import com.doaatawfik.config.AppConfig;
import com.doaatawfik.utility.TestUtility;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        Object studentController = ctx.getBean("studentController");
        Object TestUtility = ctx.getBean(TestUtility.class);

        System.out.println(studentController);
        System.out.println(TestUtility);
    }
}
