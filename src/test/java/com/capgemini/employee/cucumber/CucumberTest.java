package com.capgemini.employee.cucumber;

import org.springframework.boot.test.context.SpringBootTest;

//import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.platform.engine.Cucumber;
//import org.junit.runner.RunWith;


//@RunWith(Cucumber.class)
//@CucumberOptions(
//    features = "src/test/resources/features",
//    glue = "com.capgemini.employee.cucumber",
//    plugin = {"pretty", "json:target/cucumber.json"}
////    publish = true
//)
@Cucumber
@SpringBootTest
public class CucumberTest {

}
