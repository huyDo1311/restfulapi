package com.example.restfulapi.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public int add(int x, int y){
        return x + y;
    }

    public int subtract(int x, int y){
        return x - y;
    }

    public int multiply(int x, int y){
        return x * y;
    }

    public double divide(int x, int y){
        if(y == 0 ){
            throw new ArithmeticException("không chia bằng 0!");
        }
        return (double) x / y;
    }
}
