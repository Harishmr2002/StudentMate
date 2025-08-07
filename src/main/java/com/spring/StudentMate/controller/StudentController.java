package com.spring.StudentMate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spring.StudentMate.entity.Student;
import com.spring.StudentMate.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*") // optional: allow frontend access
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add student
    @PostMapping("/add")
    public String addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return "Student added successfully!";
    }

    // Get all students
    @GetMapping("/getAll")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get student by ID
    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    // Update student
    @PutMapping("/update")
    public String updateStudent(@RequestBody Student student) {
        studentService.updateStudent(student);
        return "Student updated successfully!";
    }

    // Delete student
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudentById(id);
        return "Student deleted successfully!";
    }
}
