Feature: Add Place API

  Scenario: Verify user is able to add place successfully
    Given Add Place payload is ready
    When user calls "ADD_PLACE" API with "POST" request
    Then API call got success with status code 200
    And response body "status" is "OK"
    And response body contains "place_id"
    And response body "scope" is "APP"