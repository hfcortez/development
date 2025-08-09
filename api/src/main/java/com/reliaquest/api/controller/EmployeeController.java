package com.reliaquest.api.controller;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Arrays;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/employee")
@Tag(name = "Employee API", description = "Employee operations")
public class EmployeeController implements IEmployeeController<Employee, EmployeeInput> {

    private final RestTemplate restTemplate;
    private static final String API_URL = "http://localhost:8112/api/v1/employee";

    public EmployeeController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    @Operation(summary = "Get all employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        Employee[] employees = restTemplate.getForObject(API_URL, Employee[].class);
        return ResponseEntity.ok(Arrays.asList(employees));
    }

    @Override
    @Operation(summary = "Search employees by name")
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(String searchString) {
        String url = API_URL + "/search/" + searchString;
        Employee[] employees = restTemplate.getForObject(url, Employee[].class);
        return ResponseEntity.ok(Arrays.asList(employees));
    }

    @Override
    @Operation(summary = "Get employee by id")
    public ResponseEntity<Employee> getEmployeeById(String id) {
        String url = API_URL + "/" + id;
        Employee employee = restTemplate.getForObject(url, Employee.class);
        return ResponseEntity.ok(employee);
    }

    @Override
    @Operation(summary = "Get highest salary of employees")
    public ResponseEntity<Integer> getHighestSalaryOfEmployees() {
        String url = API_URL + "/highestSalary";
        Integer highestSalary = restTemplate.getForObject(url, Integer.class);
        return ResponseEntity.ok(highestSalary);
    }

    @Override
    @Operation(summary = "Get top ten highest earning employee names")
    public ResponseEntity<List<String>> getTopTenHighestEarningEmployeeNames() {
        String url = API_URL + "/topTenHighestEarningEmployeeNames";
        String[] names = restTemplate.getForObject(url, String[].class);
        return ResponseEntity.ok(Arrays.asList(names));
    }

    @Override
    @Operation(summary = "Create a new employee")
    public ResponseEntity<Employee> createEmployee(EmployeeInput employeeInput) {
        Employee employee = restTemplate.postForObject(API_URL, employeeInput, Employee.class);
        return ResponseEntity.ok(employee);
    }

    @Override
    @Operation(summary = "Delete employee by id")
    public ResponseEntity<String> deleteEmployeeById(String id) {
        String url = API_URL + "/" + id;
        restTemplate.delete(url);
        return ResponseEntity.ok("Deleted employee with id: " + id);
    }
}
