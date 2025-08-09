package com.reliaquest.api.model;

public class EmployeeInput {
    private String name;
    private Integer salary;

    public EmployeeInput() {}

    public EmployeeInput(String name, Integer salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }
}
