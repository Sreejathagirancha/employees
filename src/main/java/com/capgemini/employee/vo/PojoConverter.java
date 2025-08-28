package com.capgemini.employee.vo;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PojoConverter {
	public String convertPojoToJson(EmployeeVO employeeVO) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(employeeVO);
    }
	
	public EmployeeVO convertJsonToPojo(String json) throws Exception{
		ObjectMapper objectMapper = new ObjectMapper();
		return objectMapper.readValue(json, EmployeeVO.class);
	}
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		EmployeeVO employee = new EmployeeVO();
		employee.setEmpId(1);
		employee.setFirstName("sreeja");
		employee.setLastName("Thagirancha");
		employee.setDesignation("Analyst");
		
		PojoConverter obj = new PojoConverter();
		String json = obj.convertPojoToJson(employee);
		System.out.println("Converting POJO to JSON : " + json);
		
		EmployeeVO pojo = obj.convertJsonToPojo(json);
		System.out.println("Converting JSON to POJO : " + pojo);
 
	}
 

    
}
