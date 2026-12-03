
package org.automation.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.automation.factory.DriverFactory;
import org.automation.pages.LoginPage;

import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("the user is on the SauceDemo login page")
    public void userIsOnLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.openLoginPage();
    }

    @When("the user enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("the user enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("the user clicks the login button")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("the user should be redirected to the products page")
    public void userShouldBeRedirectedToProductsPage() {

        Assert.assertTrue(
                loginPage.isProductsPageDisplayed(),
                "User was not redirected to the products page"
        );
    }

    @Then("the error message {string} should be displayed")
    public void errorMessageShouldBeDisplayed(String expectedMessage) {

        String actualMessage = loginPage.getErrorMessage();

        Assert.assertTrue(
                actualMessage.contains(expectedMessage),
                "Expected: " + expectedMessage + " | Actual: " + actualMessage
        );
    }

    // Scenario Outline data-driven testing

    @Then("the login result should be {string}")
    public void loginResultShouldBe(String expectedResult) {

        if (expectedResult.equalsIgnoreCase("success")) {

            Assert.assertTrue(
                    loginPage.isProductsPageDisplayed(),
                    "Expected successful login, but products page was not displayed"
            );

        } else if (expectedResult.equalsIgnoreCase("failure")) {

            Assert.assertTrue(
                    loginPage.isErrorMessageDisplayed(),
                    "Expected login failure, but error message was not displayed"
            );

        } else {

            Assert.fail("Unknown expected result: " + expectedResult);
        }
    }

    // External CSV data-driven testing

    @When("the user logs in using external CSV test data")
    public void userLogsInUsingExternalCSVTestData() throws IOException {

        Path filePath = Path.of(
                "src/test/resources/testdata/LoginData.csv"
        );

        List<String> lines = Files.readAllLines(filePath);

        // Skip the CSV header.
        for (int i = 1; i < lines.size(); i++) {

            if (lines.get(i).isBlank()) {
                continue;
            }

            String[] data = lines.get(i).split(",", -1);

            if (data.length != 3) {
                Assert.fail("Invalid CSV data at line: " + (i + 1));
            }

            String username = data[0].trim();
            String password = data[1].trim();
            String expectedResult = data[2].trim();

            System.out.println(
                    "\nTesting CSV record: " + i +
                            " | Username: " + username +
                            " | Expected result: " + expectedResult
            );

            // Open the login page for every CSV record.
            loginPage.openLoginPage();

            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();

            // Validate the current CSV record.
            loginResultShouldBe(expectedResult);
        }
    }

    @Then("the login result should be displayed correctly")
    public void loginResultShouldBeDisplayedCorrectly() {

        System.out.println(
                "\nAll external CSV test data records were validated successfully."
        );
    }
}
