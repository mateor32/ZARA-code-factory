# language: en
@authentication
Feature: User authentication in ZARA Supply Chain
  As a system user
  I want to log in and log out
  So that I can securely access the system features

  @login @successful
  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I log in as the administrator
    Then I should see the dashboard

  @login @failed
  Scenario: Failed login with wrong password
    Given I am on the login page
    When I log in as the administrator with an invalid password
    Then I should see a login message containing "credenciales"

  @login @failed
  Scenario: Failed login with empty fields
    Given I am on the login page
    When I enter the credentials "" and ""
    Then I should see a login message containing "completar"

  @logout
  Scenario: Log out from the dashboard
    Given I am on the login page
    When I log in as the administrator
    And I log out
    Then I should be back on the login page
