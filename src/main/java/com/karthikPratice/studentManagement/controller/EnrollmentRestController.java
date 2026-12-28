package com.karthikPratice.studentManagement.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karthikPratice.studentManagement.dto.EnrollmentDTO;
import com.karthikPratice.studentManagement.dto.EnrollmentSummaryDTO;
import com.karthikPratice.studentManagement.dto.Response.APIResponse;
import com.karthikPratice.studentManagement.service.EnrollmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentRestController {

    private static final Logger log = LoggerFactory.getLogger(EnrollmentRestController.class);

    private final EnrollmentService enrollmentService;

    public EnrollmentRestController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<EnrollmentSummaryDTO>>> getEnrolledStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        log.info("GET /api/enrollments - Fetching enrolled students");

        Page<EnrollmentSummaryDTO> enrollments = enrollmentService.getEnrolledStudents(page, size);

        APIResponse<List<EnrollmentSummaryDTO>> response = new APIResponse<>(
                "success",
                enrollments.getContent(),
                enrollments.getNumber() + 1,
                enrollments.getSize(),
                enrollments.getTotalElements(),
                enrollments.getTotalPages());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<APIResponse<EnrollmentSummaryDTO>> getStudentEnrollmentDetails(
            @PathVariable Long studentId) {

        log.info("GET /api/enrollments/{} - Fetching enrollment details", studentId);

        EnrollmentSummaryDTO enrollmentSummaryDTO = enrollmentService.findEnrolledStudentCourseDetails(studentId);

        APIResponse<EnrollmentSummaryDTO> response = new APIResponse<>("success", enrollmentSummaryDTO);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<APIResponse<EnrollmentSummaryDTO>> enrollStudent(
            @Valid @RequestBody EnrollmentDTO enrollmentDTO) {

        log.info("POST /api/enrollments - Creating student enrollment");

        enrollmentService.enrollStudentToCourses(enrollmentDTO);

        EnrollmentSummaryDTO enrollmentDetails = enrollmentService
                .findEnrolledStudentCourseDetails(enrollmentDTO.getStudentId());

        APIResponse<EnrollmentSummaryDTO> response = new APIResponse<>("success", enrollmentDetails);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
