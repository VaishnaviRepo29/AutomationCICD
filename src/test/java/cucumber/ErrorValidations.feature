
@tag
Feature: Error Validation

@tag1
 Scenario Outline: Title of the scenario outline
 Given I landed on Ecommerce Page
 Given Logged in with username <name> and password <password>
 Then "Incorrect email or password." mesage is displayed
 
 Examples:
|name                  | password     |
|testuser29@yopmail.com| TestUser1234  |