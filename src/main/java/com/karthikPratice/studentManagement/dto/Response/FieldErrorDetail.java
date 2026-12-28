package com.karthikPratice.studentManagement.dto.Response;

public class FieldErrorDetail {

    private String field;
    private String issue;

    public FieldErrorDetail() {
    }

    public FieldErrorDetail(String field, String issue) {
        this.field = field;
        this.issue = issue;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

}
