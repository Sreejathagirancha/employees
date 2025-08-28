package com.capgemini.employee.mapper;

import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.vo.EmployeeVO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring") // Enable Spring integration
public interface EmployeeMapper {
    EmployeeVO employeeToEmployeeVO(Employee employee);
}