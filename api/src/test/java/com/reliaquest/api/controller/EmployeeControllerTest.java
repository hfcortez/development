package com.reliaquest.api.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

import com.reliaquest.api.model.Employee;
import com.reliaquest.api.model.EmployeeInput;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

public class EmployeeControllerTest {

    private RestTemplate restTemplate;
    private MockRestServiceServer mockServer;
    private EmployeeController controller;

    @BeforeEach
    public void setup() {
        restTemplate = new RestTemplate();
        mockServer = MockRestServiceServer.createServer(restTemplate);
        controller = new EmployeeController(restTemplate);
    }

    @Test
    public void testGetAllEmployees() {
        String json =
                "[{\"id\":\"1\",\"name\":\"Alice\",\"salary\":1000},{\"id\":\"2\",\"name\":\"Bob\",\"salary\":1500}]";

        mockServer
                .expect(requestTo("http://localhost:8112/api/v1/employee"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        ResponseEntity<List<Employee>> response = controller.getAllEmployees();
        List<Employee> employees = response.getBody();

        assertNotNull(employees);
        assertEquals(2, employees.size());
        assertEquals("Alice", employees.get(0).getName());

        mockServer.verify();
    }

    @Test
    public void testGetEmployeeById() {
        String json = "{\"id\":\"1\",\"name\":\"Alice\",\"salary\":1000}";

        mockServer
                .expect(requestTo("http://localhost:8112/api/v1/employee/1"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        ResponseEntity<Employee> response = controller.getEmployeeById("1");
        Employee employee = response.getBody();

        assertNotNull(employee);
        assertEquals("Alice", employee.getName());

        mockServer.verify();
    }

    @Test
    public void testCreateEmployee() {
        String json = "{\"id\":\"3\",\"name\":\"Charlie\",\"salary\":1200}";

        EmployeeInput input = new EmployeeInput("Charlie", 1200);

        mockServer
                .expect(requestTo("http://localhost:8112/api/v1/employee"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        ResponseEntity<Employee> response = controller.createEmployee(input);
        Employee employee = response.getBody();

        assertNotNull(employee);
        assertEquals("Charlie", employee.getName());

        mockServer.verify();
    }

    @Test
    public void testDeleteEmployeeById() {
        mockServer
                .expect(requestTo("http://localhost:8112/api/v1/employee/1"))
                .andExpect(method(HttpMethod.DELETE))
                .andRespond(withNoContent());

        ResponseEntity<String> response = controller.deleteEmployeeById("1");

        assertEquals("Deleted employee with id: 1", response.getBody());

        mockServer.verify();
    }
}
