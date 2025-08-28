package com.capgemini.employee.batch;

import com.capgemini.employee.entity.Employee;
import org.springframework.batch.item.ItemProcessor;


public class EmployeeItemProcessor implements ItemProcessor<Employee, Employee>  {
	@Override
    public Employee process(Employee employee) {
        // Example: Capitalize designation
        employee.setDesignation(employee.getDesignation().toUpperCase());
        return employee;
    }


}
