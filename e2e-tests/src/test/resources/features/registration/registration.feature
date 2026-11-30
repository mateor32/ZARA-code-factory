# language: en
@registration
Feature: New user registration
  As a system visitor
  I want to validate the registration form rules
  So that the data complies with the HU-02 policy

  @registration @validation
  Scenario: Failed registration because passwords do not match
    Given I am on the registration page
    When I fill in the registration form with mismatched passwords
    Then I should see a registration message containing "no coinciden"

  @registration @validation
  Scenario: Failed registration because required fields are empty
    Given I am on the registration page
    When I fill in the registration form with "", "" and ""
    Then I should see a registration message containing "obligatorios"
