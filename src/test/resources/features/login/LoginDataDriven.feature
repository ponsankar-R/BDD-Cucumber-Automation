
Feature: Data Driven Login Testing

  Background:
    Given the user is on the SauceDemo login page

  @DataDriven @Positive
  Scenario Outline: Login with different valid and invalid credentials

    When the user enters username "<username>"
    And the user enters password "<password>"
    And the user clicks the login button
    Then the login result should be "<result>"

    Examples:
      | username                | password     | result  |
      | standard_user           | secret_sauce | success |
      | problem_user             | secret_sauce | success |
      | performance_glitch_user  | secret_sauce | success |
      | invalid_user             | secret_sauce | failure |
      | standard_user            | wrong_password | failure |
      | locked_out_user          | secret_sauce | failure |
