package com.example.springBootJdbc.springboothdbc.service;


import com.example.springBootJdbc.springboothdbc.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.springBootJdbc.springboothdbc.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    StudentRepo studentRepo;

    public StudentRepo getStudentRepo() {
        return studentRepo;
    }

    @Autowired
    public void setStudentRepo(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }


    public void addStudent(Student student) {
        // Logic to add a student to the database
        studentRepo.run();
    }


    public List<Student> getAllStudents() {
        // Logic to retrieve all students from the database
        return studentRepo.findAll();
    }
}
