
Feature: SauceDemo Login Functionality

  Background:
    Given the user is on the SauceDemo login page

  @Smoke @Positive
  Scenario: Successful login with valid credentials
    When the user enters username "standard_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the products page

  @Negative
  Scenario: Login with invalid username
    When the user enters username "invalid_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the error message "Username and password do not match" should be displayed

  @Negative
  Scenario: Login with invalid password
    When the user enters username "standard_user"
    And the user enters password "wrong_password"
    And the user clicks the login button
    Then the error message "Username and password do not match" should be displayed

  @Negative
  Scenario: Login with empty credentials
    When the user clicks the login button
    Then the error message "Username is required" should be displayed

  @Negative
  Scenario: Login with locked-out user
    When the user enters username "locked_out_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the error message "Sorry, this user has been locked out" should be displayed
