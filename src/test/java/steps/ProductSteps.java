package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.*;

public class ProductSteps {

    private Response response;

    @Given("get product API is available")
    public void the_product_api_is_available() {
        baseURI = "https://dummyjson.com";
    }

    @When("the user retrieves product with ID {int}")
    public void the_user_retrieves_product_with_id(Integer id) {
        response = given()
                .header("Accept", "application/json")
                .get("/products/" + id);
    }

    @Then("the get response status should be {int}")
    public void the_response_status_should_be(Integer expectedStatus) {
          assertEquals(response.getStatusCode(), expectedStatus.intValue(), "Unexpected status code");
    }
    @Then("the product title should be {string}")
    public void the_product_title_should_be(String expectedTitle) {
        String actualTitle = response.jsonPath().getString("title");
        assertEquals(actualTitle, expectedTitle, "Product title mismatch");
    }
}
