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
    And I enter username "john_demo113" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    When I click register button in registration page
    And I click on Update contact info menu in the left side
    And I enter first Name as "Nithyak" in the update Contact Info page
    And I enter last Name as "Janarthanan" in the update Contact Info page
    And I enter address as "Perumbakkam" in the update Contact Info page
    And I enter city as "Chennai" in the update Contact Info page
    And I enter state as "Tamil Nadu" in the update Contact Info page
    And I enter zip code as "600100" in the update Contact Info page
    And I enter phone number as "9788532710" in the update Contact Info page
    And I click on Update profile button
    And I click on Update contact info menu in the left side
    And I update the updated customer details into json "TC01"
    And I click on Find Transactions menu in the left side
    And I enter the amount "1000" to search a transaction
    And I click on Find Transactions button for amount search