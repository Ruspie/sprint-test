package com.example.sprint_test.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

@Aspect
@Configuration
public class TestAspectConfig {

    private final Logger log = LoggerFactory.getLogger(TestAspectConfig.class);

    @Pointcut("execution(* com.example.sprint_test.service.TestController.*(..))")
    public void testControllerMethods() {

    }

    @Before("testControllerMethods()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Point cut: before method {}", joinPoint.getSignature().getName());
    }

    @After("testControllerMethods()")
    public void logAfter(JoinPoint joinPoint) {
        log.info("Point cut: after method {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut = "testControllerMethods()",
            returning = "result"
    )
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        Integer intResult = (Integer) result;
        log.info("Point cut: AfterReturning method {}, result {}", joinPoint.getSignature().getName(), intResult);
    }

    @AfterThrowing(
            pointcut = "testControllerMethods()",
            throwing = "throwable"
    )
    public void logAfterReturning(JoinPoint joinPoint, Throwable throwable) {
        log.info("Point cut: AfterThrowing method {}, throw {}", joinPoint.getSignature().getName(), throwable.toString());
    }

    @Around("testControllerMethods()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        log.info("Point cut: Around method {} started", joinPoint.getSignature().getName());

        try {
            Object result = joinPoint.proceed();

            log.info("Point cut: Around method {} return {}", joinPoint.getSignature().getName(), result);

            return result;
        } catch (Throwable e) {
            log.error("Point cut: Around method {} throw {}", joinPoint.getSignature().getName(), e.toString());
            throw e;
        } finally {
            log.info("Point cut: Around method {} ended", joinPoint.getSignature().getName());
        }
    }

    @Pointcut("execution(* com.example.sprint_test.service.TestController.*(..))")
    public void newTestControllerMethod() {
        log.info("test222");
    }

    @Pointcut("execution(* com.example.sprint_test..some*(..))")
    public void someNamingMethods() {
        log.info("test111");
    }

    @Before("newTestControllerMethod() && someNamingMethods()")
    public void combinedPointcuts() {
        log.info("combinedPointcuts started");
    }

    @Before("bean(dependencyService)")
    public void dependencyServiceMethods(JoinPoint joinPoint) {
        log.info("dependencyService method {}", joinPoint.getSignature().getName());
    }

    @Before("within(com.example.sprint_test.service.*)")
    public void withinMethods() {
        log.info("withinMethods called");
    }

    @AfterReturning(
            pointcut = "execution(* *(Integer, Integer))",
            returning = "result"
    )
    public void intParamMethods(JoinPoint joinPoint, Object result) {
        log.info("method {}, result {}", joinPoint.getSignature().getName(), result);
    }

}
