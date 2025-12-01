package com.example.demo;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Spring context configuration class for Cucumber tests.
 * This class provides the Spring application context for all Cucumber step definitions.
 *
 * For Spring Boot 3.x and JUnit 5, this class serves as the glue between Cucumber and Spring.
 */
@SpringBootTest(
        classes = CamundaTaskManagerApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT
)
@CucumberContextConfiguration
@ActiveProfiles("test")
public class CucumberTest {
    // This class serves as the Spring context configuration for Cucumber tests
    // No additional configuration needed - Spring Boot will auto-configure everything
}