package com.example.restfulapi.controller;

import com.example.restfulapi.enity.Student;
import com.example.restfulapi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Student student){
        Student saved = studentService.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        Student student = studentService.getById(id);
        if(student == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Student not found!"));
        }
        return  ResponseEntity.ok(student);
    }
}
