package com.example.sprint_test.config;

import com.example.sprint_test.exception.resolver.MySimpleMappingExceptionResolver;
import com.example.sprint_test.interceptor.MyInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import java.util.Properties;

@EnableWebMvc
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();

        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");

        return viewResolver;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new MyInterceptor())
                .addPathPatterns("/test/hello");
    }

    @Bean
    public MySimpleMappingExceptionResolver exceptionResolver() {
        MySimpleMappingExceptionResolver resolver = new MySimpleMappingExceptionResolver();

        Properties exceptionMappings = new Properties();
        exceptionMappings.put("com.example.exception.MyException", "error");
        resolver.setExceptionMappings(exceptionMappings);

        resolver.setDefaultErrorView("global-error");

        resolver.setExceptionAttribute("exception");

        resolver.setWarnLogCategory("com.example.demo.exception.MySimpleMappingExceptionResolver");

        return resolver;
    }
}
