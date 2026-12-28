package com.karthikPratice.studentManagement.repository;

import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import com.karthikPratice.studentManagement.model.Courses;
import com.karthikPratice.studentManagement.model.Students;

public interface CourseRepository extends JpaRepository<Courses, Long> {
    boolean existsByCourseCodeIgnoreCase(String courseCode);

    boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Long id);

    Page<Courses> findByActiveTrue(Pageable pageable);

    List<Courses> findByActiveTrue(Sort sort);
}
