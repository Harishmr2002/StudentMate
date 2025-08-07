package com.spring.StudentMate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spring.StudentMate.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    // No custom code needed for basic CRUD
}
