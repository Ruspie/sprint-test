package com.example.sprint_test.service;

import org.springframework.stereotype.Service;

@Service
public class DependencyService {

    public void someAction() {
        System.out.println("DependencyService someAction called");
    }

}
