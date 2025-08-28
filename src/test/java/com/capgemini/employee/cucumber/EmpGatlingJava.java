package com.capgemini.employee.cucumber;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class EmpGatlingJava extends Simulation {

    private static final String BASE_URL = "http://localhost:8080/api/employees";

    HttpProtocolBuilder httpProtocol = http
        .baseUrl(BASE_URL)
        .acceptHeader("application/json")
        .contentTypeHeader("application/json");

    ScenarioBuilder createAndRetrieveUserScenario = scenario("Create and Retrieve User Scenario")
        .exec(
            http("Create User")
                .post("/create")
                .body(StringBody("{\"firstName\": \"Sreeja\", \"lastName\": \"Thagirancha\", \"designation\": \"Analyst\"}"))
                .check(status().is(200))
                .check(jsonPath("$.empId").saveAs("empId")) // ✅ Save empId from response
        )
        .exec(
            http("Retrieve User")
                .get("/retrieve/#{empId}") // ✅ Use saved empId
                .check(status().is(200))
                .check(jsonPath("$.firstName").is("Sreeja"))
                .check(bodyString().saveAs("responseBody"))
        )
        .exec(session -> {
            System.out.println("Retrieved Response: " + session.getString("responseBody"));
            return session;
        });

    {
        setUp(
            createAndRetrieveUserScenario.injectOpen(rampUsers(10).during(5))
        ).protocols(httpProtocol);
    }
}