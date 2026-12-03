package com.doaatawfik;

import com.doaatawfik.controller.StudentController;
import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.service.StudentService;
import com.doaatawfik.utility.StudentUtility;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        var ctx = new ClassPathXmlApplicationContext("beans.xml");

        StudentService service = ctx.getBean(StudentService.class);
        StudentRepository repo = ctx.getBean(StudentRepository.class);
        StudentController controller = ctx.getBean(StudentController.class);
        StudentUtility utility1 = ctx.getBean(StudentUtility.class);
        StudentUtility utility2 = ctx.getBean(StudentUtility.class);
//        System.out.println("Controller bean: " + controller);
//        System.out.println("Controller->service: "+controller.getService());
//        System.out.println("Service bean: " + service);
        System.out.println("Repo bean: " + repo);
        System.out.println("Repo->utility: " + repo.getUtility());
        System.out.println("Utility1: " + utility1);
        System.out.println("Utility2: " + utility2);
        System.out.println("Repo->utility: " + repo.getUtility());

    }
}
