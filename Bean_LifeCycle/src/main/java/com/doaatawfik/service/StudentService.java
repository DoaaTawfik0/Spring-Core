package com.doaatawfik.service;


import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.utility.StudentUtility;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

//@Service
public class StudentService implements BeanNameAware, InitializingBean, DisposableBean {


    @Autowired
    private StudentUtility utility;
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
        System.out.println("Instantiation Phase  ...\t Constructor called");
//        System.out.println(this);
//        System.out.println(repo);
//
//        System.out.println(utility);
    }

    public StudentUtility getUtility() {
        return utility;
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("StudentService bean name: " + name);
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("1.Initialization callback (PostConstruct) called");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("2.Initialization callback (InitializingBean) called");
    }

    public void custom_init() {
        System.out.println("3.Initialization callback (Custom_Init) called");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("1.Destruction callback (PreDestroy) called");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("2.Destruction callback (DisposableBean) called");
    }


    public void custom_destroy() {
        System.out.println("3.Destruction callback (custom_destroy) called");
    }

}
