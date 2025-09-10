package com.example.restfulapi.service;

import com.example.restfulapi.enity.Employee;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {
    private Map<Long, Employee> employees = new HashMap<>();

    public EmployeeService() {
        employees.put(1L, new Employee(1L, "Alice", "Developer"));
        employees.put(2L, new Employee(2L, "Bob", "Tester"));
    }

    public Employee getById(Long id) {
        return employees.get(id);
    }
}
