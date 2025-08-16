Feature: Login functionality

Scenario Outline: To verify login with multiple set of credentials

Given User is on the saucedemo site
When User enters valid credentials "<username>" and "<password>" 
And User clicks on the login button
Then User should be logged in the saucedemo app
And Close the browser

Examples:
|username|password|
|standard_user|secret_sauce|
#|locked_out_user|secret_sauce|
|problem_user|secret_sauce|
|performance_glitch_user|secret_sauce|