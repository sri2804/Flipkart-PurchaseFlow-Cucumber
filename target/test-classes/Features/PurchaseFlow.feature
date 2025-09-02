Feature: To test the purchase flow
Scenario: To login with valid credentials and buy a search mobile 
Given user is in the website
And hits login button
When user provides mobile number and hits request otp button
When user searches for mobile in the search box and hits enter
When user apply filters for brand Apple and vivo and sort products from low to high price
When clicked on the desired mobile phone
Then navigated to the page 
And clicked on the Buy now

