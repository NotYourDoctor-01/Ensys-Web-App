package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ensys.model.TestStudent;

@Repository
public interface TestStudentRepo extends JpaRepository<TestStudent, Integer> {

}
