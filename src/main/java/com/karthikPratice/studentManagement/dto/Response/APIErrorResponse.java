package com.karthikPratice.studentManagement.dto.Response;

public class APIErrorResponse {

    private String status;
    private int statusCode;
    private ErrorDetails error;

    public APIErrorResponse() {
    }

    public APIErrorResponse(String status, int statusCode, ErrorDetails error) {
        this.status = status;
        this.statusCode = statusCode;
        this.error = error;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public ErrorDetails getError() {
        return error;
    }

    public void setError(ErrorDetails error) {
        this.error = error;
    }

}
