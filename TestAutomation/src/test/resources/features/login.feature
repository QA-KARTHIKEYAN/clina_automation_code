Feature: Login

  Scenario: Valid login
    Given user navigates to login page
    When user logs in with valid credentials
    Then user navigates to doctor module page
    And Click register a new doctor button for this clinic
    Then Enter new doctor details
    And Select the dropdown in list
