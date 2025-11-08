Feature: Coverfox Health Insurance test
Scenario: TC01: Validate Coverfox Health Insurance plan for single person 
Given I am on home page
When I Click on get started button
And I Click on next button
And I Provide age and click on next button
And I provide pincode ,mobNumber and click on continue button
Then matching Health Insurace Plans should be displayed

