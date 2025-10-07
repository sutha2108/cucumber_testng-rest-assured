Feature: Get Product API

  Scenario: Retrieve product by ID
    Given get product API is available
    When the user retrieves product with ID 1
    Then the get response status should be 200
    And the product title should be "Essence Mascara Lash Princess"