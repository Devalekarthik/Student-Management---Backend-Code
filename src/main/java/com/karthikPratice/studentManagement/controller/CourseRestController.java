package com.karthikPratice.studentManagement.controller;

import java.util.*;

import org.springframework.data.domain.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karthikPratice.studentManagement.dto.CourseDTO;
import com.karthikPratice.studentManagement.dto.Response.APIResponse;
import com.karthikPratice.studentManagement.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/courses")
public class CourseRestController {

    private static final Logger log = LoggerFactory.getLogger(CourseRestController.class);

    private final CourseService courseService;

    public CourseRestController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<CourseDTO>>> getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        log.info("GET /api/courses - Fetching courses");

        Page<CourseDTO> courses = courseService.getCourses(page, size);

        APIResponse<List<CourseDTO>> response = new APIResponse<>(
                "success",
                courses.getContent(),
                courses.getNumber() + 1,
                courses.getSize(),
                courses.getTotalElements(),
                courses.getTotalPages());

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<CourseDTO>> getCourseById(@PathVariable Long id) {

        log.info("GET /api/courses/{} - Fetching course", id);

        CourseDTO course = courseService.getCourseById(id);

        APIResponse<CourseDTO> response = new APIResponse<>("success", course);

        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<APIResponse<CourseDTO>> createCourse(@Valid @RequestBody CourseDTO courseDTO) {

        log.info("POST /api/courses -Creating course");

        if (courseService.existsByCourseCode(courseDTO.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists.");
        }

        CourseDTO createdCourse = courseService.createCourse(courseDTO);

        APIResponse<CourseDTO> response = new APIResponse<>("success", createdCourse);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<CourseDTO>> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseDTO courseDTO) {

        log.info("PUT /api/course/{} - Updating course", id);

        if (courseService.existsByCourseCodeIgnoreCaseAndIdNot(courseDTO.getCourseCode(), id)) {

            throw new IllegalArgumentException("Course code already exists.");
        }

        CourseDTO updatedCourse = courseService.updateCourse(id, courseDTO);

        APIResponse<CourseDTO> response = new APIResponse<>("success", updatedCourse);

        return ResponseEntity.ok(response);
    }

}
