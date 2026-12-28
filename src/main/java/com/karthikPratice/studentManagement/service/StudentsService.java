package com.karthikPratice.studentManagement.service;

import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import com.karthikPratice.studentManagement.dto.EnrollmentSummaryDTO;
import com.karthikPratice.studentManagement.dto.StudentsDTO;

public interface StudentsService {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    StudentsDTO createStudent(StudentsDTO studentsDTO);

    Page<StudentsDTO> getStudentList(int page, int size);

    List<StudentsDTO> getAllStudentList();

    StudentsDTO getStudentsById(Long id);

    StudentsDTO updateStudent(Long id, StudentsDTO studentsDTO);
}
