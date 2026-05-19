package com.example.sprint_test.config;

import com.example.sprint_test.annotation.ExecutionTimeLogger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Aspect
@Configuration
public class ExecutionTimeAnnotatedAspectConfig {

    private final Logger log = LoggerFactory.getLogger(ExecutionTimeAnnotatedAspectConfig.class);

    @Around("@annotation(executionTimeLogger)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint, ExecutionTimeLogger executionTimeLogger) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();

        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } catch (Throwable throwable) {
            log.error("Class {} Method {} end. Exception: {}", className, methodName, throwable.toString());
            throw throwable;
        } finally {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            log.info("Class {} Method {} end. Duration {} ms", className, methodName, duration);
        }

    }

}
