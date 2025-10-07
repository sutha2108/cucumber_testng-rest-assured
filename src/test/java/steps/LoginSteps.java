package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.*;

public class LoginSteps {

    private Response response;

    @Given("login API is available")
    public void the_login_api_is_available() {
        baseURI = "https://dummyjson.com";
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_username_and_password(String username, String password) {
        response = given()
                .header("Content-Type", "application/json")
                .body("{\"username\":\"" + username + "\", \"password\":\"" + password + "\"}")
                .post("/auth/login");
    }

    @Then("the response status should be {int}")
    public void the_response_status_should_be(Integer expectedStatus) {
          assertEquals(response.getStatusCode(), expectedStatus.intValue(), "Unexpected status code"+response.getStatusCode());
    }


    @Then("the response should contain a token")
    public void the_response_should_contain_a_token() {
        String token = response.jsonPath().getString("refreshToken");
        assertNotNull(token, "Token should not be null");
        System.out.println("Received token: " + token);
    }
}
