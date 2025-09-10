package com.example.restfulapi.controller;

import com.example.restfulapi.enity.Employee;
import com.example.restfulapi.exception.EmployeeNotFoundException;
import com.example.restfulapi.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id){
        Employee em = employeeService.getById(id);
        if(em == null){
            throw new EmployeeNotFoundException(id);
        }
        return ResponseEntity.ok(em);
    }
}
