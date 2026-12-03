package org.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/login/LoginExternalData.feature",
        glue = {
                "org.automation.stepdefinitions",
                "org.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/external-data-report.html",
                "json:target/cucumber-reports/external-data-report.json"
        },
        monochrome = true,
        publish = false
)
public class LoginExternalDataRunner extends AbstractTestNGCucumberTests {
}