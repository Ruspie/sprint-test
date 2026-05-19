package com.example.sprint_test.config;

import com.example.sprint_test.service.DependencyService;
import com.example.sprint_test.service.LifeCycleService;
import com.example.sprint_test.service.TestController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public TestController initTestService() {
        return new TestController(new DependencyService());
    }

    @Bean(value = "lifeCycleService", initMethod = "customInit", destroyMethod = "customDestroy")
    public LifeCycleService initLifeCycleService() {
        return new LifeCycleService();
    }

}
