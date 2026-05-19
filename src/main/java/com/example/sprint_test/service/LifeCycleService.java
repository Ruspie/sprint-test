package com.example.sprint_test.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class LifeCycleService implements InitializingBean, DisposableBean {

    @PostConstruct
    public void postConstruct() {
        System.out.println("LifeCycleService postConstruct called");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("LifeCycleService preDestroy called");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("LifeCycleService destroy called");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("LifeCycleService afterPropertiesSet called");
    }

    public void customInit() {
        System.out.println("LifeCycleService customInit called");
    }

    public void customDestroy() {
        System.out.println("LifeCycleService customDestroy called");
    }
}
