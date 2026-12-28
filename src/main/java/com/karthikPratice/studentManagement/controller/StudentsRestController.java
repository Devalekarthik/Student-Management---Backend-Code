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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karthikPratice.studentManagement.dto.StudentsDTO;
import com.karthikPratice.studentManagement.dto.Response.APIResponse;
import com.karthikPratice.studentManagement.service.StudentsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/students")
public class StudentsRestController {

    private static final Logger log = LoggerFactory.getLogger(StudentsRestController.class);

    private final StudentsService studentsService;

    public StudentsRestController(StudentsService studentsService) {
        this.studentsService = studentsService;
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<StudentsDTO>>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        log.info("GET /api/students - Fetching students");

        Page<StudentsDTO> students = studentsService.getStudentList(page, size);

        APIResponse<List<StudentsDTO>> response = new APIResponse<List<StudentsDTO>>(
                "success",
                students.getContent(),
                students.getNumber() + 1,
                students.getSize(),
                students.getTotalElements(),
                students.getTotalPages());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<StudentsDTO>> getStudentById(@PathVariable Long id) {

        log.info("GET /api/students/{} - Fetching student", id);

        StudentsDTO student = studentsService.getStudentsById(id);

        APIResponse<StudentsDTO> response = new APIResponse<>("success", student);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<APIResponse<StudentsDTO>> createStudent(
            @Valid @RequestBody StudentsDTO studentsDTO) {

        log.info("POST /api/students - Creating student");

        if (studentsService.existsByEmailIgnoreCase(studentsDTO.getEmail())) {
            throw new IllegalArgumentException("Student email already exists");
        }

        StudentsDTO createdStudent = studentsService.createStudent(studentsDTO);

        APIResponse<StudentsDTO> response = new APIResponse<>("success", createdStudent);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<StudentsDTO>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentsDTO studentsDTO) {

        log.info("PUT /api/student/{} - Updating student", id);

        if (studentsService.existsByEmailIgnoreCaseAndIdNot(studentsDTO.getEmail(), id)) {
            throw new IllegalArgumentException(
                    "Student email already exists.");
        }

        StudentsDTO updatedStudent = studentsService.updateStudent(id, studentsDTO);

        APIResponse<StudentsDTO> response = new APIResponse<>("success", updatedStudent);

        return ResponseEntity.ok(response);
    }
}
