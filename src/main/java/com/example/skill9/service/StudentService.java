package com.example.skill9.service;

import com.example.skill9.model.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {

    private static Map<Integer, Student> students = new HashMap<>();

    static {

        students.put(1,new Student(1,"Sai Teja","Computer Science"));
        students.put(2,new Student(2,"Ananya Iyer","Data Science"));
        students.put(3,new Student(3,"Karthik Reddy","Artificial Intelligence"));

    }

    public Student getStudent(int id){
        return students.get(id);
    }
}