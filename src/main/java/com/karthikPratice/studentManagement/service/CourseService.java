package com.karthikPratice.studentManagement.service;

import java.util.*;

import org.springframework.data.domain.Page;

import com.karthikPratice.studentManagement.dto.CourseDTO;

public interface CourseService {

    CourseDTO createCourse(CourseDTO courseDTO);

    boolean existsByCourseCode(String code);

    boolean existsByCourseCodeIgnoreCaseAndIdNot(String code, Long id);

    Page<CourseDTO> getCourses(int page, int size);

    CourseDTO getCourseById(Long id);

    CourseDTO updateCourse(Long id, CourseDTO courseDTO);

    List<CourseDTO> getAllCourses();
}
