Feature: Study data table in BDD
Scenario: Test outlook login
Given I am on login page
When  I provide details and click on login button
|UserName| Password| msg|
|Jyoti|Js@123|Welcome|
|Test|Ts@123|Thankyou|
Then I should navigate to inbox

