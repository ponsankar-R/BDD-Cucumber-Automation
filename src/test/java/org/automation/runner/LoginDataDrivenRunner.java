
package org.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/login/LoginDataDriven.feature",
        glue = {
                "org.automation.stepdefinitions",
                "org.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/data-driven-report.html",
                "json:target/cucumber-reports/data-driven-report.json"
        },
        monochrome = true,
        publish = false
)
public class LoginDataDrivenRunner extends AbstractTestNGCucumberTests {
}
