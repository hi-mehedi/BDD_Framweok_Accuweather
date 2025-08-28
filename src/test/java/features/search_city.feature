Feature: Search City
  I am a user
  I want to handel search
  To be Click First Search Result
  To go New page and verify

  Scenario: Search City
    Given I search city "New York"
    Then Result items is displayed
    When  I Click first result
    Then Then City weather page is displayed
