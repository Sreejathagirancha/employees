package com.capgemini.employee.cucumber;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import io.cucumber.spring.CucumberContextConfiguration;

@SpringBootTest(classes = CucumberSpringConfiguration.class)
@CucumberContextConfiguration

public class CucumberSpringConfiguration {

}
