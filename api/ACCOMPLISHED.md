**The following was accomplished:**  
RestTemplate bean configuration injected via constructor to communicate with mock API  
Model classes represent your Employee entity and input DTO  
Created Controller and Model classes to interact with / call  mock API  
Unit tests mock external HTTP calls so you can test controller logic without requiring the mock API to actually run  
Added Gradle dependencies for Spring Web, Springdoc OpenAPI (Swagger/OpenAPI integration), and Spring Boot test support to interact with APIs [in build.gradle]  
Created EmployeeControllerTest for unit tests (with MockRestServiceServer) for retrieving ALL employees, retrieving employee by ID, create employee, delete employee  

**Functionality:**  
GET /api/v1/employee - Get All employees (working)  
GET /api/v1/employee/{id} - Get employee by id (working)  

Other functions, returned 500 errors, possible reasons: my unfamiliarity of server code, server endpoint functionality could be missing or not implemented correctly.
There is note in README file indicating that “This Spring Boot application mocks employee data to facilitate implementation of required endpoints in API module.
It should not be modified.”. I took this as not disturbing code on server side.


Use http://localhost:8111/swagger-ui/index.html for Swagger access

￼![Alt text](swagger-scrcapt.png)

File structure:

![Alt text](fileStruct.png)
￼
