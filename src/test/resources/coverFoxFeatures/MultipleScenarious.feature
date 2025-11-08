Feature: CoverFox Insurance Test

  Scenario: TC01: Validate Coverfox Health Insurance plan for single person
    Given User on home page
    When User Click on get started button
    And User Click on next button
    And User Provide age and click on next button
    And User provide pincode ,mobNumber and click on continue button
    Then matching Health Insurace Plans should be displayed

  Scenario: TC02: Validate Coverfox Car Insurance plan
    Given User on home page
    When User should Click on Car Insurance button
    And User should provide a valid RTO number and click on view quotes button
    And User should provide a valid detail and click on view quotes button
    Then User should get a plan details

  Scenario: TC03: Validate Coverfox Bike Insurance plan
    Given User on home page
    When User should Click on Bike Insurance button
    When User should provide a valid RTO number and select your policy is expired or not and click on view quotes
    When User should select a  bike manufacturer and click on view quotes button
    Then User should get a plan details
