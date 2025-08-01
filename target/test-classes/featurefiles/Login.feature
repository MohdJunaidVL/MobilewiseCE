Feature: User Login and Landing Page Validation

  Scenario: Successful login redirects to the application landing page
    Given the login page is opened
    When the user enters username as "junaid" and clicks continue
    And the user enters password as "Mobile@123" and clicks continue
    Then the landing page should display the text "Welcome Junaid!, Choose an Application"
    And the modules "Administration" and "Applications" should be visible