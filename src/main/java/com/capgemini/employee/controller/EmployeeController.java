package com.capgemini.employee.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.service.EmployeeService;
import com.capgemini.employee.vo.EmployeeVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService employeeService;
    @Autowired 
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @Value("${APPLICATION_NAME}")
    private String applicationName;
    
    @Operation(summary = "Create a new user")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "User successfully created"),
	    @ApiResponse(responseCode = "400", description = "Invalid input data")
	})
    @PostMapping("/create")
    public ResponseEntity<EmployeeVO> createEmployee(@RequestBody Employee employee) {
        logger.info("Received request to create employee: {}", employee);
        EmployeeVO createdEmployee = employeeService.createEmployee(employee);
        logger.info("Employee created successfully and mapped to VO: {}", createdEmployee);
        return ResponseEntity.ok(createdEmployee);
    }
    
//    @PostMapping("/create/fallback")
//    public ResponseEntity<EmployeeVO> createEmployeeFallback(@RequestBody Employee employee) {
//        logger.warn("Manually invoking fallback method for employee: {}", employee);
//        EmployeeVO fallbackEmployee = employeeService.createEmployeeFallback(employee, new RuntimeException("Manual fallback trigger"));
//        return ResponseEntity.ok(fallbackEmployee);
//    }

//    @PostMapping("/createAsync")
//    public ResponseEntity<String> createEmployeeAsync(@RequestBody Employee employee) throws InterruptedException{
//    	logger.info("Controller thread: {}", Thread.currentThread().getName());
//    	employeeService.createEmployeeAsync(employee);
//    	return ResponseEntity.ok("Employee creation started Asynchronously");
//    }
    @GetMapping("/retrieve")
    public ResponseEntity<List<EmployeeVO>> getAllEmployees() {
        logger.info("Received request to fetch all employees");
        List<EmployeeVO> employees = employeeService.getAllEmployees();
        logger.info("Total employees fetched and mapped to VO: {}", employees.size());
        return ResponseEntity.ok(employees);
    }
    
//    @GetMapping("/retrieveAsync")
//    public CompletableFuture<ResponseEntity<List<EmployeeVO>>>  getAllEmployeeAsyn() throws InterruptedException{
//    	//System.out.println("controller start. Thread: "+ Thread.currentThread().getName());
//    	return employeeService.getAllEmployeesAsync().thenApply(employeeVoList -> { 
//    		System.out.println("Controller end. Thread: " + Thread.currentThread().getName());
//    	return ResponseEntity.ok(employeeVoList); 
//    	});
//    }
    @GetMapping("/retrieve/{empid}")  
    public ResponseEntity<?> getEmployeeById(@PathVariable("empid") int empid) {
        try {
            logger.info("Fetching employee with empId: {}", empid);
            EmployeeVO employee = employeeService.getEmployeeByEmpId(empid);

            if (employee == null) {
                logger.warn("Employee with empId {} not found.", empid);
                return ResponseEntity.status(404).body("Employee with empId " + empid + " not found");
            }

            logger.info("Successfully fetched employee: {}", employee);
            return ResponseEntity.ok(employee);

        } catch (Exception e) {
            logger.error("Error fetching employee with empId {}: {}", empid, e.getMessage());
            return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
        }
    }
    
//    @GetMapping("/Async")
//    public ResponseEntity<String> getAllEmployeeAsync() throws InterruptedException{
//    	System.out.println("Controller started: " + Thread.currentThread().getName());
//    	employeeService.getAllEmployeesAsync();
//    	return ResponseEntity.ok("Async request started");
//    }
   @GetMapping("/health")
    public ResponseEntity<String> healthCheck() throws InterruptedException {
        logger.info("Health check request received.");
        System.out.println("Application name from configmap: "+ applicationName);
        return ResponseEntity.ok("Employee Service is running successfully!");
    }

}