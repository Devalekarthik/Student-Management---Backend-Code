package com.karthikPratice.studentManagement.dto;

import java.util.*;

public class DashboardDTO {

    private long totalStudents;
    private long totalCourses;
    private long totalEnrolledStudents;
    private long totalEnrollments;
    private List<EnrollmentSummaryDTO> recentEnrollments;

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(long totalCourses) {
        this.totalCourses = totalCourses;
    }

    public long getTotalEnrolledStudents() {
        return totalEnrolledStudents;
    }

    public void setTotalEnrolledStudents(long totalEnrolledStudents) {
        this.totalEnrolledStudents = totalEnrolledStudents;
    }

    public long getTotalEnrollments() {
        return totalEnrollments;
    }

    public void setTotalEnrollments(long totalEnrollments) {
        this.totalEnrollments = totalEnrollments;
    }

    public List<EnrollmentSummaryDTO> getRecentEnrollments() {
        return recentEnrollments;
    }

    public void setRecentEnrollments(List<EnrollmentSummaryDTO> recentEnrollments) {
        this.recentEnrollments = recentEnrollments;
    }

}
