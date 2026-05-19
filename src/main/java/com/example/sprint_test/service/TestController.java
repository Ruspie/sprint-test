package com.example.sprint_test.service;

import com.example.sprint_test.annotation.ExecutionTimeLogger;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
@Scope("prototype")
public class TestController {

    @Setter
    @Getter
    private String name;
    private final DependencyService dependencyService;

    @ExecutionTimeLogger
    public Integer someMethod() {
        System.out.println("TestService someMethod called");
        dependencyService.someAction();

        //throw new RuntimeException("My test exception");
        return 42;
    }

    @ExecutionTimeLogger
    public Integer calc(Integer firstOperand, Integer secondOperand) throws InterruptedException {
        Random random = new Random();

        Thread.sleep(random.nextInt(100, 1000));

        return firstOperand + secondOperand;
    }

    @ExecutionTimeLogger
    public Integer minus(Integer firstOperand, Integer secondOperand, Integer thirdOperand) throws InterruptedException {
        Random random = new Random();

        Thread.sleep(random.nextInt(500, 750));

        return firstOperand - secondOperand - thirdOperand;
    }

    public void anotherMethod() {
        System.out.println("TestService anotherMethod called");
        dependencyService.someAction();
    }

}
