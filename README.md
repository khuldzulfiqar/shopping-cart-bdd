# Shopping Cart BDD Testing

## Setup
- Java 17+
- Maven 3.10+

## Run tests
mvn test

## Run a specific tag group
mvn test "-Dcucumber.filter.tags=@smoke"
mvn test "-Dcucumber.filter.tags=@regression"
mvn test "-Dcucumber.filter.tags=not @negative"

## Run everything (including negative scenarios normally excluded by default)
mvn test "-Dcucumber.filter.tags="

## Reports
HTML and JSON reports are generated at:
- target/cucumber-reports/cucumber.html
- target/cucumber-reports/cucumber.json

A copy of the HTML report is committed at reports/cucumber.html

## Project structure
- src/main/java/shop/Cart.java — core cart logic
- src/test/resources/features/cart.feature — Gherkin scenarios (15 total)
- src/test/java/shop/World.java — shared state (cart, caught exception), injected via picocontainer
- src/test/java/shop/CartSteps.java — step definitions
- src/test/java/shop/RunCucumberTest.java — JUnit 5 + Cucumber runner
- src/test/resources/junit-platform.properties — default tag filter and report plugins