package com.doaatawfik.controller;

import com.doaatawfik.service.StudentService;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    public StudentService getService() {
        return service;
    }
}
