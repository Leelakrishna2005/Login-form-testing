Feature: Login Test

  Scenario Outline: Login validation
    Given User is on login page
    When User enters "<username>" and "<password>"
    And Click login button
    Then User should see "<message>"

    Examples:
      | username    | password               | message                              |
      | tomsmith    | SuperSecretPassword!   | You logged into a secure area!       |
      | tomsmith    | SuperSecretPassword!   | You logged into a secure area!       |
      | wronguser   | wrongpassword          | Invalid Login                        |
      | wronguser   | wrongpassword          | Invalid Login                        |