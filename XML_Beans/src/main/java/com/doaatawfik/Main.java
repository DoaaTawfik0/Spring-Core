package com.doaatawfik;

import com.doaatawfik.controller.StudentController;
import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.service.StudentService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        var ctx = new ClassPathXmlApplicationContext("beans.xml");

        StudentService service = ctx.getBean(StudentService.class);
        StudentRepository repo = ctx.getBean(StudentRepository.class);
        StudentController controller = ctx.getBean(StudentController.class);

        System.out.println("Controller bean: " + controller);
        System.out.println("Controller->service: "+controller.getService());
        System.out.println("Service bean: " + service);
        System.out.println("Repo bean: " + repo);

    }
}
