Feature: Login

  @loginPositive
  Scenario: Success login
    Given User launches Chrome browser
    When User opens ilcarro HomePage
    And User clicks on Log in link
    And User enters correct data
    And User clicks on Yalla button

    Then User verifies success message is displayed
    And User closes browser

  @wrongPassword
  Scenario Outline: Login with correct email and wrong password
    Given User launches Chrome browser
    When User opens ilcarro HomePage
    And User clicks on Log in link
    And User enters correct email and wrong password
      | email   | password   |
      | <email> | <password> |
    And User clicks on Yalla button

    Then User verifies error message is displayed
    And User closes browser
    Examples:
      | email             | password   |
      | test222@gmail.com | Test123451 |
      | test222@gmail.com | test123451 |
      | test222@gmail.com | TEST123451! |
      | test222@gmail.com | Еуые12345! |

