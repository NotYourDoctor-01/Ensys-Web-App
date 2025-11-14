package com.ensys.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.Subjects;

public interface SubjectRepo extends JpaRepository<Subjects, Long> {
    List<Subjects> findByCourseAndYearAndSemester(String course, int year, String semester);
}
