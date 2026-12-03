package com.doaatawfik.service;


import com.doaatawfik.repo.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
        System.out.println("Instantiation Phase  ...\t Constructor called");
        System.out.println(this);
        System.out.println(repo);
    }

}
