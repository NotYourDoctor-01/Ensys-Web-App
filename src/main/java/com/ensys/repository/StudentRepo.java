package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {
    Student findTopByOrderByIdDesc();
}
