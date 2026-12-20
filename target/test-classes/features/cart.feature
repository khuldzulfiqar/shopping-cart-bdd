Feature: Shopping Cart
  As a customer
  I want to add items to my cart and see accurate totals
  So that I can trust the price before checking out

  Background:
    Given an empty cart

  @smoke @regression
  Scenario: Add one item to an empty cart
    When the customer adds 2 "Pen" to the cart
    Then the cart should contain 2 "Pen"
    And the subtotal should be $4

  @regression
  Scenario: Add the same item twice increases its quantity
    When the customer adds 1 "Notebook" to the cart
    And the customer adds 2 "Notebook" to the cart
    Then the cart should contain 3 "Notebook"

  @regression
  Scenario: Remove an item from the cart
    And the cart contains 2 "Pen"
    When the customer removes "Pen" from the cart
    Then the cart should not contain "Pen"

  @regression
  Scenario: Empty cart total is zero
    Then the subtotal should be $0

  @regression
  Scenario: Subtotal of mixed items
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 2 "Pen" to the cart
    Then the subtotal should be $44

  @smoke @regression
  Scenario: Shipping is charged below the free threshold
    When the customer adds 1 "Pen" to the cart
    Then the shipping fee should be $5

  @smoke @regression
  Scenario: Shipping is free at or above the threshold
    When the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    Then the shipping fee should be $0

  @negative @regression
  Scenario: Quantity of zero is refused
    When the customer tries to add 0 "Pen" to the cart
    Then the error "Quantity must be at least 1" should be shown

  @negative @regression
  Scenario: Adding an eleventh unit is refused
    And the cart contains 10 "Pen"
    When the customer tries to add 1 "Pen" to the cart
    Then the error "Cannot have more than 10 of Pen" should be shown

  @negative @regression
  Scenario: Removed item does not reappear in the cart
    And the cart contains 3 "Notebook"
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"
    And the subtotal should be $0

  @regression
  Scenario Outline: Discount codes and shipping boundary
    Given the cart contains <backpacks> "Backpack"
    And the cart contains <headphones> "Headphones"
    When the customer applies the code "<code>"
    Then the discounted subtotal should be $<discountedSubtotal>
    And the shipping fee should be $<shippingFee>

    Examples:
      | backpacks | headphones | code   | discountedSubtotal | shippingFee |
      | 0         | 1          | SAVE10 | 54                  | 0           |
      | 2         | 0          | SAVE10 | 72                  | 0           |
      | 1         | 1          | SAVE20 | 80                  | 0           |

  @regression
  Scenario: Add multiple items at once using a data table
    When the customer adds these items:
      | item       | quantity |
      | Pen        | 3        |
      | Notebook   | 2        |
      | Backpack   | 1        |
    Then the cart should contain 3 "Pen"
    And the cart should contain 2 "Notebook"
    And the cart should contain 1 "Backpack"
    And the subtotal should be $56
  @negative @regression
  Scenario: Invalid discount code is refused
    When the customer tries to apply the code "FAKECODE"
    Then the error "Invalid code" should be shown