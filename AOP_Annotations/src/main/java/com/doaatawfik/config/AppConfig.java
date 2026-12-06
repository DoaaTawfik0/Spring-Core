package com.doaatawfik.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.doaatawfik")
@EnableAspectJAutoProxy()
public class AppConfig {


}
