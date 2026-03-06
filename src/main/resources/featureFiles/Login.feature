
@etag1
Feature: SauceDemo Login with multiple credentials

  Background: 
    Given I open the SauceDemo login page

  Scenario Outline: Login with different username and password combinations
    When I login with username "<username>" and password "<password>"
    Then I should see "<result>"

    Examples: 
      | username        | password     | result       |
      | standard_user   | secret_sauce | Products     |
      | locked_out_user | secret_sauce | Epic sadface |
      | problem_user    | secret_sauce | Products     |
      | invalid_user    | wrong_pass   | Epic sadface |
