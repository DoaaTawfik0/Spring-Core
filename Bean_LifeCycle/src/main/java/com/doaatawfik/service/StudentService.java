package com.doaatawfik.service;


import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.utility.StudentUtility;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//@Service
public class StudentService implements InitializingBean {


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
}
