package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.ensys.model.Student;

public interface StudentRepo extends JpaRepository<Student, Long>, JpaSpecificationExecutor<Student> {
    Student findTopByOrderByIdDesc();
}
