package com.example.StudentManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.StudentManagementSystem.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{

}