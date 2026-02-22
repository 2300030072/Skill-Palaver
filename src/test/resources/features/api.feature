Feature: Automated Validation of RESTful APIs

  Scenario: Validate POST request with valid payload
    Given User sets endpoint "/users"
    And User sets payload
    When User sends POST request
    Then Response status code should be 201
    And Response time should be less than 2000 ms

  Scenario: Validate GET request with valid endpoint
    Given User sets endpoint "/users"
    When User sends GET request
    Then Response status code should be 200
    And Response time should be less than 2000 ms

  Scenario: Validate GET request with invalid endpoint
    Given User sets endpoint "/invalid"
    When User sends GET request
    Then Response status code should be 200
    And Response time should be less than 2000 ms

  Scenario: Validate PUT request to update existing record
    Given User sets endpoint "/users"
    And User sets payload
    When User sends POST request
    And User sets endpoint "/users"
    When User sends PUT request
    Then Response status code should be 200
    And Response time should be less than 2000 ms

  Scenario: Validate DELETE request for existing record
    Given User sets endpoint "/users"
    And User sets payload
    When User sends POST request
    And User sets endpoint "/users"
    When User sends DELETE request
    Then Response status code should be 200
    And Response time should be less than 2000 ms

  Scenario: Validate POST request with missing required fields
    Given User sets endpoint "/users"
    And User sets invalid payload
    When User sends POST request
    Then Response status code should be 201
    And Response time should be less than 2000 ms