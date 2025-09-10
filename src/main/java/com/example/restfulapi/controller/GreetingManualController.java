package com.example.restfulapi.controller;

import com.example.restfulapi.service.GreetingServiceNormal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/manual")
public class GreetingManualController {
    private final GreetingServiceNormal greetingServiceNormal;

    @Autowired
    public GreetingManualController(GreetingServiceNormal greetingServiceNormal){
        this.greetingServiceNormal = greetingServiceNormal;
    }

    @GetMapping("/greet-bean")
    public String greet(@RequestParam String name) {
        return greetingServiceNormal.sayHello(name);
    }
}
