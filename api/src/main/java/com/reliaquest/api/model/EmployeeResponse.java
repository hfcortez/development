package com.reliaquest.api.model;

import java.util.List;

public class EmployeeResponse {

    private List<Employee> data;
    private String status;

    public EmployeeResponse() {}

    public List<Employee> getData() {
        return data;
    }

    public void setData(List<Employee> data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
