package com.example.springBootJdbc.springboothdbc;

import com.example.springBootJdbc.springboothdbc.model.Student;
import com.example.springBootJdbc.springboothdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringboothdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringboothdbcApplication.class, args);

		Student student = context.getBean(Student.class);
		student.setRollNo(101);
		student.setName("John Doe");
		student.setMarks(85);
		System.out.println("Student Details: " + student);

		StudentService studentService = context.getBean(StudentService.class);
		studentService.addStudent(student);
		List<Student> s1 = studentService.getAllStudents();
		System.out.println("All Students: " + s1);


		System.out.println("Spring Boot JDBC Application Started Successfully!");

	}

}
