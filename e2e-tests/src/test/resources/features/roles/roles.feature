# language: en
@roles
Feature: Role management
  As a system administrator
  I want to create, list and delete roles
  So that I can control user permissions

  Background:
    Given I am on the login page
    When I log in as the administrator
    Then I should see the dashboard

  @roles @create
  Scenario: Create a new role
    Given I am on the roles section
    When I create a new role with a unique name
    Then the created role should appear in the roles list
    And I should see a roles message containing "creado"

  @roles @create @description
  Scenario: Create a role with a description
    Given I am on the roles section
    When I create a role named "AuditorQA" with description "Role with audit permissions"
    Then the created role should appear in the roles list

  @roles @delete
  Scenario: Delete a created role
    Given I am on the roles section
    When I create a new role with a unique name
    Then the created role should appear in the roles list
    And I delete the created role
    Then the created role should not appear in the roles list
