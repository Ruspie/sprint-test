package com.example.sprint_test.service;

import org.springframework.stereotype.Service;

@Service
public class SingletonService {

    public SingletonService() {
        System.out.println("SingletonService constructor" + System.currentTimeMillis());
    }

}
