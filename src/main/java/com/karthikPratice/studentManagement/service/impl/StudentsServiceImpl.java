package com.karthikPratice.studentManagement.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.karthikPratice.studentManagement.dto.CourseDTO;
import com.karthikPratice.studentManagement.dto.StudentsDTO;
import com.karthikPratice.studentManagement.model.Students;
import com.karthikPratice.studentManagement.repository.StudentsRepository;
import com.karthikPratice.studentManagement.service.StudentsService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentsServiceImpl implements StudentsService {

    private static final Logger log = LoggerFactory.getLogger(StudentsServiceImpl.class);

    private final StudentsRepository studentsRepository;
    private final ModelMapper mapper;

    public StudentsServiceImpl(StudentsRepository studentsRepository, ModelMapper mapper) {
        this.studentsRepository = studentsRepository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByEmailIgnoreCase(String email) {

        log.info("email from create student");
        return studentsRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    public StudentsDTO createStudent(StudentsDTO studentsDTO) {

        log.info("saving student data");
        Students students = mapper.map(studentsDTO, Students.class);

        Students saved = studentsRepository.save(students);

        return mapper.map(saved, StudentsDTO.class);

    }

    @Override
    public Page<StudentsDTO> getStudentList(int page, int size) {

        log.info("list of students from:{}", page);

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Direction.ASC, "id"));
        return studentsRepository.findByActiveTrue(pageRequest)
                .map(student -> mapper.map(student, StudentsDTO.class));
    }

    @Override
    public StudentsDTO getStudentsById(Long id) {

        Students students = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Students Found"));

        return mapper.map(students, StudentsDTO.class);
    }

    @Override
    public boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id) {

        log.info("email from update page:{},id:{}", email, id);

        return studentsRepository.existsByEmailIgnoreCaseAndIdNot(email, id);
    }

    @Override
    public StudentsDTO updateStudent(Long id, StudentsDTO studentsDTO) {

        Students students = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found"));

        mapper.map(studentsDTO, students);

        students.setId(id);

        Students updated = studentsRepository.save(students);

        return mapper.map(updated, StudentsDTO.class);
    }

    @Override
    public List<StudentsDTO> getAllStudentList() {

        return studentsRepository.findByActiveTrue().stream()
                .map(student -> mapper.map(student, StudentsDTO.class))
                .collect(Collectors.toList());
    }

}
