package com.ensys.specs;

import org.springframework.data.jpa.domain.Specification;
import com.ensys.model.Student;

public class StudentSpecs {

        public static Specification<Student> hasYearLevel(String yearLevel) {
                return (root, query, cb) -> yearLevel == null || yearLevel.isEmpty()
                                ? null
                                : cb.equal(root.get("yearLevel"), yearLevel);
        }

        public static Specification<Student> hasCourse(String course) {
                return (root, query, cb) -> course == null || course.isEmpty()
                                ? null
                                : cb.equal(root.get("course"), course);
        }

        public static Specification<Student> hasSemester(String semester) {
                return (root, query, cb) -> semester == null || semester.isEmpty()
                                ? null
                                : cb.equal(root.get("semester"), semester);
        }
}
