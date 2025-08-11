package com.example.springBootJdbc.springboothdbc.repo;

import com.example.springBootJdbc.springboothdbc.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    public void run() {
        // Logic to interact with the database
        System.out.println("Running StudentRepo logic...");
    }

    public List<Student> findAll() {
        // Logic to retrieve all students from the database
        System.out.println("Retrieving all students...");
        return new ArrayList<>(); // Placeholder for actual student retrieval logic
    }

}
