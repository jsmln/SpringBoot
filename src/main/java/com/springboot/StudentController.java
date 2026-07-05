package com.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    // Create a new student
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // View all students
    @GetMapping("/all")
    public List<Student> getAll() {
        return repository.findAll();
    }
}