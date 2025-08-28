Feature: Temperature Unit
  I am a user
  I want to handel temperature unit
  To be copy and go to setting change unit
  To be displayed Fahrenheit

  Scenario: Change temperature unit from Celsius to Fahrenheit
    Then The temperature should be indicated in Metric "C"
    When I click Menu Button
    And  I Click Setting Link
    Then The settings page is displayed
    When I change temperature Unit "F"
    And I navigate back
    Then The temperature should be indicated in Metric "F"
