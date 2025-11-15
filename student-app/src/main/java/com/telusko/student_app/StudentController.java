package com.telusko.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/")

public class StudentController {

    @Autowired
    StudentRepo repo;

    @GetMapping("/getStudents")
    public List<Student> getStudents(){
        return repo.findAll();
    }

    @GetMapping("/addStudents")
    public void addStudent(){
        Student s = new Student();
        s.setName("Rajat");
        s.setAge(21);

        repo.save(s);
    }
}
