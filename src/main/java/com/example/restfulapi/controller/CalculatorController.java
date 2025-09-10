package com.example.restfulapi.controller;

import com.example.restfulapi.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {
    private final CalculatorService calculatorService;

    @Autowired
    public CalculatorController(CalculatorService calculatorService){
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public int add(@RequestParam int x, @RequestParam int y){
        return calculatorService.add(x,y);
    }

    @GetMapping("/subtract")
    public int subtract(@RequestParam int x, @RequestParam int y){
        return calculatorService.subtract(x,y);
    }

    @GetMapping("/multiply")
    public int multiply(@RequestParam int x, @RequestParam int y){
        return calculatorService.multiply(x,y);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam int x, @RequestParam int y){
        return calculatorService.divide(x,y);
    }
}
