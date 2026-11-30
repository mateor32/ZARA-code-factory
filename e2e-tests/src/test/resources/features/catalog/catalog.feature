# language: en
@catalog
Feature: Catalog management (categories and templates)
  As a system administrator
  I want to create categories and templates
  So that I can organize the product catalog

  Background:
    Given I am on the login page
    When I log in as the administrator
    Then I should see the dashboard

  @categories @create
  Scenario: Create a new category with a unique name
    Given I am on the categories section
    When I create a category with a unique name
    Then the created category should appear in the categories list
    And I should see a categories message containing "creada"

  @categories @create
  Scenario: Create a category with an explicit name
    Given I am on the categories section
    When I create a category named "Sportswear QA"
    Then the created category should appear in the categories list

  @templates @validation
  Scenario: A template cannot be created without a category (business rule)
    Given I am on the templates section
    When I create a template with a unique name
    Then I should see a templates message containing "categoría"

  @templates @full-flow
  Scenario: Create a category and an associated template
    Given I am on the categories section
    When I create a category named "Accessories QA"
    Then the created category should appear in the categories list
    Given I am on the templates section
    When I create a template named "Belt QA" with category "Accessories QA"
    Then the created template should appear in the templates list
