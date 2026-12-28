package com.karthikPratice.studentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karthikPratice.studentManagement.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudent_IdAndCourse_Id(Long studentId, Long courseId);
}
