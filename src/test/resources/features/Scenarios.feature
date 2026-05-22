Feature: ParaBank Customer Registration

  Scenario: Register a new customer in ParaBank

    Given I enter first name "John" in registration page
    And I enter last name "Smith" in registration page
    And I enter address "12 Anna Street" in registration page
    And I enter city "Chennai" in registration page
    And I enter state "TN" in registration page
    And I enter zip code "600001" in registration page
    And I enter phone number "9876543210" in registration page
    And I enter SSN "123456789" in registration page
    And I enter username "john_demo" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    When I click register button in registration page

  Scenario: Transfer funds between accounts

    Given I enter first name "Jon" in registration page
    And I enter last name "Smith" in registration page
    And I enter address "12 Anna Street" in registration page
    And I enter city "Chennai" in registration page
    And I enter state "TN" in registration page
    And I enter zip code "600001" in registration page
    And I enter phone number "9876543210" in registration page
    And I enter SSN "123456789" in registration page
    And I enter username "E_demo" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    And I click register button in registration page
    And I click transfer funds menu
    And I enter amount "500" in transfer funds page
    And I enter amount "100" in transfer funds page
    And I select from account in transfer funds page
    And I select to account in transfer funds page
    When I click transfer button in transfer funds page


  Scenario: Bill payment in ParaBank

    Given I enter first name "Jon" in registration page
    And I enter last name "Smith" in registration page
    And I enter address "12 Anna Street" in registration page
    And I enter city "Chennai" in registration page
    And I enter state "TN" in registration page
    And I enter zip code "600001" in registration page
    And I enter phone number "9876543210" in registration page
    And I enter SSN "123456789" in registration page
    And I enter username "Erin_demo" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    And I click register button in registration page
    And I click bill pay menu
    And I enter payee name "John" in bill pay page
    And I enter address "12 Anna Street" in bill pay page
    And I enter city "Chennai" in bill pay page
    And I enter state "TN" in bill pay page
    And I enter zip code "600001" in bill pay page
    And I enter phone number "9876543210" in bill pay page
    And I enter account number "12345" in bill pay page
    And I enter verify account number "12345" in bill pay page
    And I enter amount "500" in bill pay page
    And I select first account in bill pay page
    When I click send payment button in bill pay page

  Scenario: ParaBank

    Given I enter first name "Jon" in registration page
    And I enter last name "Smith" in registration page
    And I enter address "12 Anna Street" in registration page
    And I enter city "Chennai" in registration page
    And I enter state "TN" in registration page
    And I enter zip code "600001" in registration page
    And I enter phone number "9876543210" in registration page
    And I enter SSN "123456789" in registration page
    And I enter username "jnh_demo" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    And I click register button in registration page
    And I click bill pay menu
    And I enter payee name "John" in bill pay page
    And I enter address "12 Anna Street" in bill pay page
    And I enter city "Chennai" in bill pay page
    And I enter state "TN" in bill pay page
    And I enter zip code "600001" in bill pay page
    And I enter phone number "9876543210" in bill pay page
    And I enter account number "13566" in bill pay page
    And I enter verify account number "13566" in bill pay page
    And I enter amount "500" in bill pay page
    And I select first account in bill pay page
    And I click send payment button in bill pay page
    And I click transfer funds menu
    And I enter amount "100" in transfer funds page
    And I select from account in transfer funds page
    And I select to account in transfer funds page
    When I click transfer button in transfer funds page