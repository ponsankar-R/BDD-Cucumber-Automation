//
//package org.automation.hooks;
//
//import io.cucumber.java.Before;
//import io.cucumber.java.After;
//import org.automation.factory.DriverFactory;
//
//public class Hooks {
////    hooks execute before and after each individual scenario
//    @Before
//    public void setUp() {
//        DriverFactory.createDriver();
//    }
//
//    @After
//    public void tearDown() {
//        DriverFactory.quitDriver();
//    }
//}


package org.automation.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.automation.factory.DriverFactory;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.createDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();

        try {

            if (scenario.isFailed() && driver != null) {

                byte[] screenshot =
                        ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

                // Create screenshots directory
                Path screenshotDirectory = Path.of("target/screenshots");
                Files.createDirectories(screenshotDirectory);

                // Save screenshot as PNG
                String fileName = scenario.getName()
                        .replaceAll("[^a-zA-Z0-9-_]", "_")
                        + ".png";

                Files.write(
                        screenshotDirectory.resolve(fileName),
                        screenshot
                );

                // Attach screenshot to Cucumber report
                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure Screenshot"
                );

                System.out.println(
                        "Screenshot saved: target/screenshots/" + fileName
                );
            }

        } catch (IOException e) {

            System.out.println("Screenshot saving failed: " + e.getMessage());

        } finally {

            DriverFactory.quitDriver();
        }
    }
}

