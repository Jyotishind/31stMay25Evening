Feature: Coverfox Health  Insurance 
Scenario: TC01: Validate coverfox Health  insurance for single person 
	Given user on Home page 
	When user click on Get Started Button 
	And user click on next button 
	And user Provide age as "23" and click on next button 
	And user should enter a pincode as "401502" and mobileNumber as "7867564567" and click on continue button 
	Then user get the matching policy result as "49" 
	
Scenario: TC02: Validate CoverFox address details page error messages 
	Given user on Home page 
	When user click on Get Started Button 
	And user click on next button 
   And user Provide age as "43" and click on next button 
	And user click on continue button 
	Then Validate error messages