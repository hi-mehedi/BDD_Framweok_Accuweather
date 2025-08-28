Feature: Recent Location
  I am a user
  I want to handel search
  To be Click First Search Result and navigate Back
  To be click Recent Location and verify search result and header result is same

  Scenario: Recent Location
    When  I search city "London"
    And I Click first result
    And I navigate back
    Then Main page is Displayed
    When I Click first city in recent result
    Then The city name "London" is visible weather page
