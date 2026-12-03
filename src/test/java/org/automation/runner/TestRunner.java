
package org.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",

        glue = {
                "org.automation.stepdefinitions",
                "org.automation.hooks"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"
        },

        monochrome = true,
        publish = false
)

public class TestRunner extends AbstractTestNGCucumberTests {
}
