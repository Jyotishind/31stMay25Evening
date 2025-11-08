Feature: Coverfox Health Insurance 
Scenario Outline: TC01: Validate Coverfox Health Insurance for Multiple User 
	Given User on Home page 
	When User click on Get Started Button 
	And User click on Next Button 
	And User should enter  "<age>" and click on Next Button 
	And User should enter "<pincode>" and "<mobileNumber>" and click on Continue Button 
	Then User get the /matching "<Result>" 
	
	Examples: 
		|age|pincode|mobileNumber|Result|
		|23|401501|7867564567|45|
		|34|411015|4354658798|65|
		|54|611267|7857674567|32|