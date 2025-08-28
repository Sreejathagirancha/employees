package com.capgemini.employee.cucumber;
import org.springframework.beans.factory.annotation.Autowired;
import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.service.EmployeeService;
import com.capgemini.employee.vo.EmployeeVO;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmployeeStepDefinations {
	@Autowired
    private EmployeeService employeeService;
		private Employee employee;
	    private EmployeeVO savedEmployee;

	    @Given("an employee with first name {string}, last name {string}, and designation {string}")
	    public void an_employee_with_first_name_last_name_and_designation(String string, String string2, String string3) {
	    	employee = new Employee();
	        employee.setFirstName(string);
	        employee.setLastName(string2);
	        employee.setDesignation(string3);
	        
	    }
	    @When("the employee is created")
	    public void the_employee_is_created() {
	    	savedEmployee = employeeService.createEmployee(employee);
	        throw new io.cucumber.java.PendingException();
	    }
	    @Then("the employee should be saved and retrievable by ID")
	    public void the_employee_should_be_saved_and_retrievable_by_id() {
	    	EmployeeVO retrieved = employeeService.getEmployeeByEmpId(savedEmployee.getEmpId());
	        assertNotNull(retrieved);
	        assertEquals(savedEmployee.getFirstName(), retrieved.getFirstName());
	        throw new io.cucumber.java.PendingException();
	    }
	    
	    
	    
	    
//	    @Given("an employee with first name {string}, last name {string}, and designation {string}")
//	    public void createEmployee(String firstName, String lastName, String designation) {
//	        employee = new Employee();
//	        employee.setFirstName(firstName);
//	        employee.setLastName(lastName);
//	        employee.setDesignation(designation);
//	    }
//
//	    @When("the employee is created")
//	    public void saveEmployee() {
//	        savedEmployee = employeeService.createEmployee(employee);
//	    }
//
//	    @Then("the employee should be saved and retrievable by ID")
//	    public void verifyEmployeeSaved() {
//	        EmployeeVO retrieved = employeeService.getEmployeeByEmpId(savedEmployee.getEmpId());
//	        assertNotNull(retrieved);
//	        assertEquals(savedEmployee.getFirstName(), retrieved.getFirstName());
//	    }


}
