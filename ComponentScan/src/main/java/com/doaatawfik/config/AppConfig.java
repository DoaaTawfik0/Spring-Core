package com.doaatawfik.config;

import com.doaatawfik.Main;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan(basePackages = "com.doaatawfik")
@ComponentScan(basePackageClasses = Main.class)
public class AppConfig {
}
