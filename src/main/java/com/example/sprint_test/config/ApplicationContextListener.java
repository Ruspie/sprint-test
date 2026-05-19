package com.example.sprint_test.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.ContextStartedEvent;
import org.springframework.context.event.ContextStoppedEvent;
import org.springframework.context.event.EventListener;

@Configuration
public class ApplicationContextListener implements ApplicationListener<ApplicationEvent> {

    @EventListener
    public void handleApplicationReady(ApplicationReadyEvent event) {
        System.out.println("handleApplicationReady called");
    }

    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        if (event instanceof ContextRefreshedEvent) {
            System.out.println("Контекст обновлён");
        } else if (event instanceof ContextStartedEvent) {
            System.out.println("Контекст запущен");
        } else if (event instanceof ContextStoppedEvent) {
            System.out.println("Контекст остановлен");
        }
    }

    @Override
    public boolean supportsAsyncExecution() {
        return ApplicationListener.super.supportsAsyncExecution();
    }
}
