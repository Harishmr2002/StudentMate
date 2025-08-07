package com.spring.StudentMate.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.StudentMate.entity.Student;
import com.spring.StudentMate.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Add new student
    public void addStudent(Student student) {
        studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get single student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Update student
    public void updateStudent(Student student) {
        studentRepository.save(student);
    }

    // Delete student
    public void deleteStudentById(int id) {
        studentRepository.deleteById(id);
    }
}
