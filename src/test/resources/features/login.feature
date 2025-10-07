Feature: Login

  Scenario: Valid login
    Given login API is available
    When the user logs in with username "emilys" and password "emilyspass"
    Then the response status should be 200
    And the response should contain a token
