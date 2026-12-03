package com.doaatawfik.controller;

import com.doaatawfik.service.StudentService;

public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    public StudentService getService() {
        return service;
    }
}
