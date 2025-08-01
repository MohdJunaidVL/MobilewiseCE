Feature: User Login and Landing Page Validation

  Background:
    Given the login page is opened
    When the user enters username as "junaid" and clicks continue
    And the user enters password as "Mobile@123" and clicks continue
    Then the landing page should display the text "Welcome Junaid!, Choose an Application"
    And the modules "Administration" and "Applications" should be visible

  Scenario: Verify the homepage
    When the user clicks o the "Connected Enterprise" administration
    Then the homepage should display the "Home, LLM Configuration, User Management, Analytics" modules
    And the "Add Application, Customer Users List" buttons
