@tag
Feature: Purchase the Order from Ecommerce website
I want to use this template for my Feature 

Background:
Given I landed on Ecommerce Page

@tag2
Scenario Outline: Positive test of submit the order
Given Logged in with username <name> and password <password>
When  I add the product <productName> to Cart
And CheckOut <productName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page

Examples:
|name                  | password     | productName     |
|testuser29@yopmail.com| TestUSer123  | Adidas Original |




 