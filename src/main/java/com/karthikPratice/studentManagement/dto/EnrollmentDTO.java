package com.karthikPratice.studentManagement.dto;

import java.util.*;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class EnrollmentDTO {

    @NotNull(message = "Please select a Student.")
    private Long studentId;

    @NotEmpty(message = "Please select atleast 1 course.")
    private List<Long> courseIds;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }
}