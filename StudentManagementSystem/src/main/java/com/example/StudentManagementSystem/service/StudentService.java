package com.example.StudentManagementSystem.service;

import java.util.List;

import com.example.StudentManagementSystem.model.Student;

public interface StudentService {

    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudentById(Long id);

    void deleteStudent(Long id);

}
