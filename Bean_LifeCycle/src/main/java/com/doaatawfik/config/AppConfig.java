package com.doaatawfik.config;

import com.doaatawfik.repo.StudentRepository;
import com.doaatawfik.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.doaatawfik")
public class AppConfig {

    @Bean(initMethod = "custom_init", destroyMethod = "custom_destroy")
    public StudentService studentService(StudentRepository studentRepository) {
        return new StudentService(studentRepository);
    }
}
