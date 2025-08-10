package com.reliaquest.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import com.reliaquest.api.model.EmployeeResponse;
import com.reliaquest.api.model.EmployeeSingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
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
        try {
            String jsonResponse = restTemplate.getForObject(API_URL, String.class);
            ObjectMapper mapper = new ObjectMapper();
            EmployeeResponse employeeResponse = mapper.readValue(jsonResponse, EmployeeResponse.class);

            if (employeeResponse != null && employeeResponse.getData() != null) {
                return ResponseEntity.ok(employeeResponse.getData());
            } else {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @Operation(summary = "Search employees by name")
    public ResponseEntity<List<Employee>> getEmployeesByNameSearch(String searchString) {
        try {
            String url = API_URL + "/search/" + searchString;
            String jsonResponse = restTemplate.getForObject(url, String.class);
            ObjectMapper mapper = new ObjectMapper();
            EmployeeResponse employeeResponse = mapper.readValue(jsonResponse, EmployeeResponse.class);

            if (employeeResponse != null && employeeResponse.getData() != null) {
                return ResponseEntity.ok(employeeResponse.getData());
            } else {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @Operation(summary = "Get employee by id")
    public ResponseEntity<Employee> getEmployeeById(String id) {

        try {
            String url = API_URL + "/" + id;

            // Get raw JSON from the API
            String jsonResponse = restTemplate.getForObject(url, String.class);

            // Deserialize into wrapper class
            ObjectMapper mapper = new ObjectMapper();
            EmployeeSingleResponse employeeResponse = mapper.readValue(jsonResponse, EmployeeSingleResponse.class);

            // Return the Employee if present
            if (employeeResponse != null && employeeResponse.getData() != null) {
                return ResponseEntity.ok(employeeResponse.getData());
            } else {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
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
        EmployeeResponse response = restTemplate.getForObject(url, EmployeeResponse.class);
        if (response == null || response.getData() == null) {
            return ResponseEntity.noContent().build();
        }
        // Sort by salary descending, then map to names and limit to top 10
        List<String> topTenNames = response.getData().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getSalary(), e1.getSalary()))
                .limit(10)
                .map(Employee::getName)
                .collect(Collectors.toList());
        //        String[] names = restTemplate.getForObject(url, String[].class);
        return ResponseEntity.ok((topTenNames));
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
