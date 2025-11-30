package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.Student;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Long> {
    Student findTopByOrderByIdDesc();

    List<Student> findByYearLevelAndCourseAndSemester(String yearLevel, String course, String semester);

    List<Student> findByYearLevelAndCourse(String yearLevel, String course);

    List<Student> findByCourseAndSemester(String course, String semester);

    List<Student> findByYearLevelAndSemester(String yearLevel, String semester);

    List<Student> findByCourse(String course);

    List<Student> findBySemester(String semester);

    List<Student> findByYearLevel(String yearLevel);
}
