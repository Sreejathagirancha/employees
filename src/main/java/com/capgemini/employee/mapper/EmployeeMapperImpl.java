package com.capgemini.employee.mapper;

import com.capgemini.employee.entity.Employee;
import com.capgemini.employee.vo.EmployeeVO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-26T13:14:40+0530",
    comments = "version: 1.5.3.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.13.jar, environment: Java 17.0.4.1 (Eclipse Adoptium)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeVO employeeToEmployeeVO(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeVO employeeVO = new EmployeeVO();

        employeeVO.setEmpId( employee.getEmpId() );
        employeeVO.setFirstName( employee.getFirstName() );
        employeeVO.setLastName( employee.getLastName() );
        employeeVO.setDesignation( employee.getDesignation() );

        return employeeVO;
    }
}
