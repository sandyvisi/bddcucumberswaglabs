Feature: swaglabs login funtionality
  Scenario: Enter valid user name and password to login


    When user enters valid username and password "standard_user" "secret_sauce"
    Then user should be able to login

