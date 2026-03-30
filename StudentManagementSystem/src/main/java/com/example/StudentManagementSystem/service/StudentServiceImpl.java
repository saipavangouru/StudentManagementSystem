package com.example.StudentManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentManagementSystem.model.Student;
import com.example.StudentManagementSystem.repo.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
    StudentRepository studentRepository;
    
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found"));
    }

    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }

}
