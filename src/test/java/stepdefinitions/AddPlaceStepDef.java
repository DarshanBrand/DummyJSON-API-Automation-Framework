package stepdefinitions;

import builders.RequestSpecBuilderUtil;
import builders.ResponseSpecBuilderUtil;
import enums.Endpoints;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import payloads.AddPlacePayloadBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.hasKey;

public class AddPlaceStepDef {

    RequestSpecification request;
    Response response;

    @Given("Add Place payload is ready")
    public void add_place_payload_is_ready() {

        request = given()
                .spec(RequestSpecBuilderUtil.AddPlaceSpec()).log().all()
                .body(AddPlacePayloadBuilder.buildAddPlacePayload());
    }

    @When("user calls {string} API with {string} request")
    public void user_calls_api_with_request(String apiName, String method) {

        Endpoints resourceAPI = Endpoints.valueOf(apiName);

        if (method.equalsIgnoreCase("POST")) {
            response = request.when().post(resourceAPI.getPath());
        } else if (method.equalsIgnoreCase("GET")) {
            response = request.when().get(resourceAPI.getPath());
        }
    }

    @Then("API call got success with status code {int}")
    public void api_call_success(int statusCode) {
        response.then()
                .spec(ResponseSpecBuilderUtil.getResponseSpec(statusCode))
                .log().all();
    }

    @Then("response body {string} is {string}")
    public void response_body_is(String key, String value) {
        response.then().assertThat().body(key, equalTo(value));
    }

    @Then("response body contains {string}")
    public void response_body_contains(String key) {
        response.then().assertThat().body("$", hasKey(key));

        response.then().log().all();
    }
}