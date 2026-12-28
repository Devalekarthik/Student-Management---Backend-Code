package com.karthikPratice.studentManagement.service.impl;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.karthikPratice.studentManagement.dto.CourseDTO;
import com.karthikPratice.studentManagement.dto.EnrollmentDTO;
import com.karthikPratice.studentManagement.dto.EnrollmentSummaryDTO;
import com.karthikPratice.studentManagement.model.Courses;
import com.karthikPratice.studentManagement.model.Enrollment;
import com.karthikPratice.studentManagement.model.Students;
import com.karthikPratice.studentManagement.repository.CourseRepository;
import com.karthikPratice.studentManagement.repository.EnrollmentRepository;
import com.karthikPratice.studentManagement.repository.StudentsRepository;
import com.karthikPratice.studentManagement.service.EnrollmentService;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private static final Logger log = LoggerFactory.getLogger(EnrollmentServiceImpl.class);

    private EnrollmentRepository enrollmentRepository;
    private StudentsRepository studentsRepository;
    private CourseRepository courseRepository;
    private final ModelMapper mapper;

    EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository, StudentsRepository studentsRepository,
            CourseRepository courseRepository, ModelMapper mapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentsRepository = studentsRepository;
        this.courseRepository = courseRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public void enrollStudentToCourses(EnrollmentDTO enrollmentDTO) {
        log.info("request from enrollStudentToCourses");

        Students students = studentsRepository.findById(enrollmentDTO.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not Found"));

        for (Long courseId : enrollmentDTO.getCourseIds()) {
            Courses course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course Not Found"));

            if (enrollmentRepository.existsByStudent_IdAndCourse_Id(enrollmentDTO.getStudentId(), courseId)) {
                continue;
            }

            Enrollment enrollment = new Enrollment();
            enrollment.setCourse(course);
            enrollment.setStudent(students);

            students.getEnrollments().add(enrollment);
            course.getEnrollments().add(enrollment);

            // studentsRepository.save(students);
            // courseRepository.save(course);

            enrollmentRepository.save(enrollment);

        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentSummaryDTO> getEnrolledStudents(int page, int size) {

        log.info("list of enrolled from:{}", page);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Direction.DESC, "id"));

        // First query: Get paginated students
        Page<Students> studentsPage = studentsRepository.findEnrolledStudents(pageRequest);

        // Get student IDs from the current page
        List<Long> studentIds = studentsPage.getContent()
                .stream()
                .map(Students::getId)
                .toList();

        // Second query: Fetch students with enrollments and courses
        List<Students> studentsWithDetails = studentsRepository.findEnrolledStudentsWithDetails(studentIds);

        // Map fetched students using their IDs
        Map<Long, Students> studentMap = studentsWithDetails.stream()
                .collect(Collectors.toMap(Students::getId, student -> student));

        // Preserve the original pagination order while mapping DTOs
        return studentsPage.map(student -> {

            Students detailedStudent = studentMap.get(student.getId());

            EnrollmentSummaryDTO dto = new EnrollmentSummaryDTO();

            dto.setStudentId(detailedStudent.getId());
            dto.setStudentName(
                    detailedStudent.getFirstName() + " " + detailedStudent.getLastName());
            dto.setEmail(detailedStudent.getEmail());

            dto.setCourseCount(detailedStudent.getEnrollments().size());

            BigDecimal totalFee = detailedStudent.getEnrollments().stream()
                    .map(enrollment -> enrollment.getCourse().getFee())
                    .filter(fee -> fee != null)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            dto.setTotalFee(totalFee);

            return dto;
        });
    }

    @Override
    @Transactional(readOnly = true)
    public EnrollmentSummaryDTO findEnrolledStudentCourseDetails(Long studentId) {

        Students detailedStudent = studentsRepository
                .findEnrolledStudentCourseDetails(studentId)
                .orElseThrow(() -> new RuntimeException(
                        "Enrolled student not found with ID: " + studentId));

        EnrollmentSummaryDTO dto = new EnrollmentSummaryDTO();

        dto.setStudentId(detailedStudent.getId());

        dto.setStudentName(
                detailedStudent.getFirstName() + " "
                        + detailedStudent.getLastName());

        dto.setEmail(detailedStudent.getEmail());

        dto.setCourseCount(detailedStudent.getEnrollments().size());

        BigDecimal totalFee = detailedStudent.getEnrollments()
                .stream()
                .map(enrollment -> enrollment.getCourse().getFee())
                .filter(fee -> fee != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        dto.setTotalFee(totalFee);

        List<CourseDTO> courseList = detailedStudent.getEnrollments().stream()
                .map(enrollment -> enrollment.getCourse())
                .map(course -> mapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());

        dto.setCourseList(courseList);

        return dto;
    }
}
