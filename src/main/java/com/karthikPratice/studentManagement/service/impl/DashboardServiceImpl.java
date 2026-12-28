
package com.karthikPratice.studentManagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.karthikPratice.studentManagement.dto.DashboardDTO;
import com.karthikPratice.studentManagement.dto.EnrollmentSummaryDTO;
import com.karthikPratice.studentManagement.repository.CourseRepository;
import com.karthikPratice.studentManagement.repository.EnrollmentRepository;
import com.karthikPratice.studentManagement.repository.StudentsRepository;
import com.karthikPratice.studentManagement.service.DashboardService;
import com.karthikPratice.studentManagement.service.EnrollmentService;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final StudentsRepository studentsRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentService enrollmentService;

    public DashboardServiceImpl(
            StudentsRepository studentsRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository,
            EnrollmentService enrollmentService) {

        this.studentsRepository = studentsRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.enrollmentService = enrollmentService;
    }

    @Override
    public DashboardDTO getDashboardSummary() {

        DashboardDTO dashboardDTO = new DashboardDTO();

        long totalStudents = studentsRepository.count();
        long totalCourses = courseRepository.count();
        long totalEnrolledStudents = studentsRepository.countDistinctEnrolledStudents();
        long totalEnrollments = enrollmentRepository.count();

        List<EnrollmentSummaryDTO> recentEnrollments = enrollmentService.getEnrolledStudents(0, 5).getContent();

        dashboardDTO.setTotalStudents(totalStudents);
        dashboardDTO.setTotalCourses(totalCourses);
        dashboardDTO.setTotalEnrolledStudents(totalEnrolledStudents);
        dashboardDTO.setTotalEnrollments(totalEnrollments);
        dashboardDTO.setRecentEnrollments(recentEnrollments);

        return dashboardDTO;
    }
}
