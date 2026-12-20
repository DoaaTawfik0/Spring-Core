
package com.doaatawfik.config;

import com.doaatawfik.controller.AboutController;
import com.doaatawfik.controller.HomeController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.BeanNameUrlHandlerMapping;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;
import org.springframework.web.servlet.mvc.Controller;
import org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter;
import org.springframework.web.servlet.mvc.SimpleControllerHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.springframework.web.servlet.resource.ResourceHttpRequestHandler;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import java.util.List;
import java.util.Map;

@Configuration
@ComponentScan(basePackages = "com.doaatawfik.controller")
public class WebConfig {

    // 1. Annotation-based handler mapping
    @Bean
    public RequestMappingHandlerMapping handlerMapping() {
        RequestMappingHandlerMapping mapping =
                new RequestMappingHandlerMapping();

        mapping.setOrder(0);

        return mapping;
    }

    // 2. Annotation-based handler adapter
    @Bean
    public RequestMappingHandlerAdapter handlerAdapter() {

        RequestMappingHandlerAdapter adapter =
                new RequestMappingHandlerAdapter();

        return adapter;
    }

    // 3. Handler mapping for interface-based controllers
    @Bean
    public BeanNameUrlHandlerMapping beanNameUrlHandlerMapping() {

        BeanNameUrlHandlerMapping mapping =
                new BeanNameUrlHandlerMapping();

        mapping.setOrder(1);

        return mapping;
    }

    // 4. Adapter for Controller interface
    @Bean
    public SimpleControllerHandlerAdapter simpleControllerHandlerAdapter() {
        return new SimpleControllerHandlerAdapter();
    }

    // 5. Adapter for HttpRequestHandler interface
    @Bean
    public HttpRequestHandlerAdapter httpRequestHandlerAdapter() {
        return new HttpRequestHandlerAdapter();
    }

    // 6. Register legacy Controller using its URL as bean name
    @Bean(name = "/home")
    public Controller homeController() {
        return new HomeController();
    }

    // 7. Register HttpRequestHandler using its URL as bean name
    @Bean(name = "/about")
    public HttpRequestHandler aboutController() {
        return new AboutController();
    }

    @Bean
    public ResourceHttpRequestHandler cssResourceHandler() throws Exception {

        ResourceHttpRequestHandler handler =
                new ResourceHttpRequestHandler();

        handler.setLocations(
                List.of(new ClassPathResource("/static/css/"))
        );

        handler.afterPropertiesSet();

        return handler;
    }

    @Bean
    public SimpleUrlHandlerMapping resourceHandlerMapping(
            ResourceHttpRequestHandler cssResourceHandler) {

        SimpleUrlHandlerMapping mapping =
                new SimpleUrlHandlerMapping();

        mapping.setUrlMap(
                Map.of("/css/**", cssResourceHandler)
        );

        mapping.setOrder(2);

        return mapping;
    }

    // 10. JSP View Resolver
    @Bean
    public InternalResourceViewResolver viewResolver() {

        return new InternalResourceViewResolver(
                "/WEB-INF/views/", ".jsp"
        );
    }
}
