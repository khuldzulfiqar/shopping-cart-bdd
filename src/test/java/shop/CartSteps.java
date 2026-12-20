package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$([0-9]+)")
    public Integer money(String value) {
        return Integer.parseInt(value);
    }

    @Before
    public void setUp() {
        world.setCart(new Cart());
        world.setCaughtException(null);
    }

    @After
    public void tearDown() {
        world.setCart(null);
        world.setCaughtException(null);
    }

    @AfterStep
    public void logFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed in scenario: " + scenario.getName());
        }
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        world.setCart(new Cart());
    }

    @Given("the cart contains {int} {string}")
    public void the_cart_contains(Integer quantity, String item) {
        if (quantity > 0) {
            world.getCart().addItem(item, quantity);
        }
    }

    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds_to_the_cart(Integer quantity, String item) {
        world.getCart().addItem(item, quantity);
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String item) {
        world.getCart().removeItem(item);
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(Integer quantity, String item) {
        assertEquals(quantity, world.getCart().getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String item) {
        assertFalse(world.getCart().hasItem(item));
    }

    @Then("the subtotal should be {money}")
    public void the_subtotal_should_be(Integer amount) {
        assertEquals(amount, world.getCart().getSubtotal());
    }

    @Then("the shipping fee should be {money}")
    public void the_shipping_fee_should_be(Integer amount) {
        assertEquals(amount, world.getCart().getShippingFee());
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void the_customer_tries_to_add_to_the_cart(Integer quantity, String item) {
        try {
            world.getCart().addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.setCaughtException(e);
        }
    }

    @When("the customer tries to apply the code {string}")
    public void the_customer_tries_to_apply_the_code(String code) {
        try {
            world.getCart().applyDiscountCode(code);
        } catch (IllegalArgumentException e) {
            world.setCaughtException(e);
        }
    }

    @Then("the error {string} should be shown")
    public void the_error_should_be_shown(String expectedMessage) {
        assertEquals(expectedMessage, world.getCaughtException().getMessage());
    }

    @When("the customer applies the code {string}")
    public void the_customer_applies_the_code(String code) {
        world.getCart().applyDiscountCode(code);
    }

    @Then("the discounted subtotal should be {money}")
    public void the_discounted_subtotal_should_be(Integer amount) {
        assertEquals(amount, world.getCart().getDiscountedSubtotal());
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.getCart().addItem(item, quantity);
        }
    }
}