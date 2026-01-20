package com.example.testing.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Greeting {

    @GetMapping("/")
    public String greeting(){
        System.out.println("Method is called at " + Thread.currentThread().getName());
        return "Returned from simple spring boot server";
    }

}
