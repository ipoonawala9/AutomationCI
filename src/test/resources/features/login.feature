Feature: Login Page Security and Functional Testing
  As a QA Engineer
  I want to validate the login page security and functionality
  So that users are protected from common attacks

  Background:
    Given the user is on the login page

  Scenario: Valid login credentials
    When the user enters username "student" and password "Password123"
    And the user clicks the login button
    Then the user should be redirected to the success page

  Scenario: SQL Injection attempt
    When the user enters username "' OR 1=1 --" and password "hacked"
    And the user clicks the login button
    Then an error message should be displayed
    And the URL should not contain "logged-in-successfully"

  Scenario Outline: XSS attempt in multiple fields
    When the user enters "<xss_payload>" in the <field> field
    Then no JavaScript alert should be triggered

    Examples:
      | xss_payload                  | field    |
      | <script>alert(1)</script>    | username |
      | <img src=x onerror=alert(1)> | password |
