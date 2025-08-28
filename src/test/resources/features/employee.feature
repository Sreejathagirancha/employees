Feature: Employee Management

  Scenario: Create a new employee
    Given an employee with first name "John", last name "Doe", and designation "Developer"
    When the employee is created
    Then the employee should be saved and retrievable by ID
