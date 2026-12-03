package com.doaatawfik.service;


import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.utility.StudentUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentUtility utility;
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
        System.out.println("Instantiation Phase  ...\t Constructor called");
        System.out.println(this);
        System.out.println(repo);

        System.out.println(utility);
    }

    public StudentUtility getUtility() {
        return utility;
    }
}
