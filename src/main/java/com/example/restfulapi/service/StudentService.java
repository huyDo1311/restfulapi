package com.example.restfulapi.service;

import com.example.restfulapi.enity.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {
    private Map<Long, Student> students = new HashMap<>();
    private long nextId = 1;

    public Student add(Student student){
        student.setId(nextId++);
        students.put(student.getId(),student);
        return student;
    }

    public Student getById(Long id) {
        return students.get(id);
    }
}
