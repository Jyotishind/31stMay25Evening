Feature: Multiple test data for coverfox Health Insurance 

Scenario Outline:
TC01: validate coverfox Health Insurance plan for single person with multiple test 
	Given I am on home page 
	When I Click on get started button 
	And I Click on next button 
	And  I provide "<age>" and click on next button 
	And  I provide "<pincode>" "<mobNumber>" and click on continue button 
	Then  matching Health Insurace Plans should be displayed as "<result>" 
	
	Examples: 
		| age | pincode | mobNumber |result|
		| 22 | 416404 | 7178766789 | 43|
		| 45 | 312315 | 8976567898 |35|
		| 19 | 404405 | 6756456578 |43|