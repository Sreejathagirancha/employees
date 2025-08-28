package com.capgemini.employee.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.repository.EmployeeRepository;
import com.capgemini.employee.vo.EmployeeVO;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import com.capgemini.employee.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class EmployeeService {
	private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    //private static final String EMPLOYEE_SERVICE_CB="employeeServiceCB";
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }
    //@CircuitBreaker(name = EMPLOYEE_SERVICE_CB,fallbackMethod="createEmployeeFallback")
    public EmployeeVO createEmployee(Employee employee) {
        logger.info("Received request to create employee: {}", employee);
        Employee savedEmployee = employeeRepository.save(employee);
        EmployeeVO employeeVO = employeeMapper.employeeToEmployeeVO(savedEmployee);
        logger.info("Successfully mapped employee to VO: {}", employeeVO);
        return employeeVO;
    }
//    
//    public EmployeeVO createEmployeeFallback(Employee employee, Throwable t) {
//    	EmployeeVO fallback=new EmployeeVO();
//    	fallback.setEmpId(-1);
//    	fallback.setFirstName("sreeja");
//    	fallback.setLastName("Thagirancha");
//    	fallback.setDesignation(null);
//    	return fallback;
//    }
//    @Async
//    public void createEmployeeAsync(Employee employee) throws InterruptedException {
//    	logger.info("Async method started on thread: {}", Thread.currentThread().getName());
//    	employeeRepository.save(employee);
//    	logger.info("Employee saved asynchronously: {}", employee);
//    	Thread.sleep(2000);
//    }
    public List<EmployeeVO> getAllEmployees() {
        logger.info("Fetching all employees from repository...");
        List<Employee> employees = employeeRepository.findAll();
        
        if (employees.isEmpty()) {
            logger.warn("No employees found in the database.");
            return List.of();
        }
       List<EmployeeVO> employeeVOs = employees.stream()
                .map(employeeMapper::employeeToEmployeeVO)
                .collect(Collectors.toList());

        logger.info("Successfully mapped {} employees to VO.", employeeVOs.size());
        return employeeVOs;
    }
    
//    public CompletableFuture<List<EmployeeVO>> getAllEmployeesAsync() throws InterruptedException{
//    	//System.out.println("start async method. Thread: "+ Thread.currentThread().getName());
//    	Thread.sleep(1000);
//    	List<EmployeeVO> employeeVos=this.getAllEmployees();
//    	//System.out.println("end async method. Thread: "+ Thread.currentThread().getName());
//    	return CompletableFuture.completedFuture(employeeVos);
//    }
    public EmployeeVO getEmployeeByEmpId(int empId) {
        logger.info("Looking for employee with ID: {}", empId);
        Employee employee = employeeRepository.findById(empId).orElse(null);
        if (employee == null) {
            logger.warn("No employee found with ID: {}", empId);
            return null;
        }
        return employeeMapper.employeeToEmployeeVO(employee);
    }
    
    
  //@Async
//  public void numbers() {
//  	for(int i=1;i<=10;i++) {
//  		System.out.println(i);
//  		try {
//  			Thread.sleep(1000);
//  		}
//  		catch(InterruptedException e) {
//  			logger.error("Thread was interrupted",e);
//  			Thread.currentThread().interrupt();
//  		}
//
//  		
//
//  		
//  	}
//  }

}




