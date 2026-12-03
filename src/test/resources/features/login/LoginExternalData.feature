
Feature: External File Data Driven Login Testing

  Background:
    Given the user is on the SauceDemo login page

  @ExternalData
  Scenario: Login using credentials from external CSV file
    When the user logs in using external CSV test data
    Then the login result should be displayed correctly
