package com.karthikPratice.studentManagement.service;

import org.springframework.data.domain.Page;

import com.karthikPratice.studentManagement.dto.EnrollmentDTO;
import com.karthikPratice.studentManagement.dto.EnrollmentSummaryDTO;

public interface EnrollmentService {

    void enrollStudentToCourses(EnrollmentDTO enrollmentDTO);

    Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size);

    EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long StudentId);
}
