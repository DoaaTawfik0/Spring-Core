package com.doaatawfik.config;

import com.doaatawfik.Main;
import com.doaatawfik.annotation.MyAnnotation;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
//@ComponentScan(basePackages = "com.doaatawfik")
//@ComponentScan(basePackageClasses = Main.class)
//@ComponentScan(basePackageClasses = Main.class
//        , includeFilters = @ComponentScan.Filter(
//        type = FilterType.ANNOTATION,
//        classes = MyAnnotation.class)
//)
@ComponentScan(basePackageClasses = Main.class
        , includeFilters = @ComponentScan.Filter(
        type = FilterType.ANNOTATION,
        classes = MyAnnotation.class)
        , excludeFilters = @ComponentScan.Filter(
        type = FilterType.REGEX,
        pattern = ".*mock.*")
)
public class AppConfig {
}
