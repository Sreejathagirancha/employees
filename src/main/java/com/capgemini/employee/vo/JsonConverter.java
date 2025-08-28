package com.capgemini.employee.vo;

import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.persistence.jaxb.JAXBContextFactory;
import org.eclipse.persistence.jaxb.JAXBMarshaller;
import org.eclipse.persistence.jaxb.MarshallerProperties;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class JsonConverter {

	public static void main(String[] args) throws Exception {
		EmployeeVO emp = new EmployeeVO();
        emp.setEmpId(1);
        emp.setFirstName("sreeja");
        emp.setLastName("Thagirancha");
        emp.setDesignation("Analyst");
 
        Map<String, Object> properties = new HashMap<>();
        properties.put("eclipselink.media-type", "application/json");
        properties.put("eclipselink.json.include-root", false);
        JAXBContext jaxbContext = JAXBContextFactory.createContext(new Class[]{EmployeeVO.class}, properties);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(emp, System.out);
		

  }
}
