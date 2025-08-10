package com.reliaquest.api.controller;

import static org.assertj.core.api.Assertions.assertThat;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.ExpectedCount;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.client.match.MockRestRequestMatchers;
import org.springframework.test.web.client.response.MockRestResponseCreators;
import org.springframework.web.client.RestTemplate;

@SpringBootTest
public class EmployeeControllerTest {

    private RestTemplate restTemplate;
    private MockRestServiceServer mockServer;

    private EmployeeController employeeController;

    private static final String API_URL = "http://localhost:8112/api/v1/employee";

    @BeforeEach
    public void setup() {
        restTemplate = new RestTemplate();
        mockServer = MockRestServiceServer.createServer(restTemplate);
        employeeController = new EmployeeController(restTemplate);
    }

    @Test
    public void testGetAllEmployees() throws Exception {
        String jsonResponse =
                """
                {
                  "data": [
                    {
                      "id": "1",
                      "employee_name": "John Doe",
                      "employee_salary": 50000,
                      "employee_age": 30,
                      "employee_title": "Developer",
                      "employee_email": "john.doe@example.com"
                    },
                    {
                      "id": "2",
                      "employee_name": "Jane Smith",
                      "employee_salary": 60000,
                      "employee_age": 25,
                      "employee_title": "Designer",
                      "employee_email": "jane.smith@example.com"
                    }
                  ],
                  "status": "Successfully processed request."
                }
                """;

        mockServer
                .expect(ExpectedCount.once(), MockRestRequestMatchers.requestTo(API_URL))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.GET))
                .andRespond(MockRestResponseCreators.withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        var response = employeeController.getAllEmployees();

        mockServer.verify();

        List<Employee> employees = response.getBody();

        assertThat(employees).isNotNull();
        assertThat(employees).hasSize(2);
        assertThat(employees.get(0).getName()).isEqualTo("John Doe");
        assertThat(employees.get(1).getSalary()).isEqualTo(60000);
    }

    @Test
    public void testGetEmployeeById() throws Exception {
        String employeeId = "1";
        String jsonResponse =
                """
                    {
                      "data": {
                          "id": "1",
                          "employee_name": "John Doe",
                          "employee_salary": 50000,
                          "employee_age": 30,
                          "employee_title": "Developer",
                          "employee_email": "john.doe@example.com"
                      },
                      "status": "Successfully processed request."
                    }
                    """;

        mockServer
                .expect(ExpectedCount.once(), MockRestRequestMatchers.requestTo(API_URL + "/" + employeeId))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.GET))
                .andRespond(MockRestResponseCreators.withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        var response = employeeController.getEmployeeById(employeeId);

        mockServer.verify();

        Employee employee = response.getBody();

        assertThat(employee).isNotNull();
        assertThat(employee.getId()).isEqualTo(employeeId);
        assertThat(employee.getTitle()).isEqualTo("Developer");
    }

    @Test
    public void testCreateEmployee() throws Exception {
        EmployeeInput input = new EmployeeInput("Alice Wonderland", 70000, 28, "QA Engineer", "alice@example.com");

        String jsonResponse =
                """
                {
                    "id": "3",
                    "employee_name": "Alice Wonderland",
                    "employee_salary": 70000,
                    "employee_age": 28,
                    "employee_title": "QA Engineer",
                    "employee_email": "alice@example.com"
                }
                """;

        mockServer
                .expect(ExpectedCount.once(), MockRestRequestMatchers.requestTo(API_URL))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.POST))
                .andRespond(MockRestResponseCreators.withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        var response = employeeController.createEmployee(input);

        mockServer.verify();

        Employee employee = response.getBody();

        assertThat(employee).isNotNull();
        assertThat(employee.getId()).isEqualTo("3");
        assertThat(employee.getName()).isEqualTo("Alice Wonderland");
    }

    @Test
    public void testDeleteEmployeeById() throws Exception {
        String employeeId = "3";

        mockServer
                .expect(ExpectedCount.once(), MockRestRequestMatchers.requestTo(API_URL + "/" + employeeId))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.DELETE))
                .andRespond(MockRestResponseCreators.withNoContent());

        var response = employeeController.deleteEmployeeById(employeeId);

        mockServer.verify();

        assertThat(response.getBody()).contains(employeeId);
    }
}
