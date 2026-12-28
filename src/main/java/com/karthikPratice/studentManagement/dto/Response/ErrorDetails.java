package com.karthikPratice.studentManagement.dto.Response;

import java.util.*;

public class ErrorDetails {

    private String code;
    private String messgae;
    private List<FieldErrorDetail> details;

    public ErrorDetails() {
    }

    public ErrorDetails(String code, String messgae, List<FieldErrorDetail> details) {
        this.code = code;
        this.messgae = messgae;
        this.details = details;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessgae() {
        return messgae;
    }

    public void setMessgae(String messgae) {
        this.messgae = messgae;
    }

    public List<FieldErrorDetail> getDetails() {
        return details;
    }

    public void setDetails(List<FieldErrorDetail> details) {
        this.details = details;
    }

}
