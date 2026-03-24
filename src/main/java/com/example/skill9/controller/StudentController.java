package com.example.skill9.controller;

import com.example.skill9.model.Student;
import com.example.skill9.service.StudentService;
import com.example.skill9.exception.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        if(id<=0){
            throw new InvalidInputException("Student ID must be positive");
        }

        Student student = service.getStudent(id);

        if(student == null){
            throw new StudentNotFoundException("Student with ID "+id+" not found");
        }

        return student;
    }
}