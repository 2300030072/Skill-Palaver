package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.ApiPage;
import io.restassured.path.json.JsonPath;

public class ApiStepDefinition {

    ApiPage apiPage = new ApiPage();
    String endpoint;
    String payload;

    @Given("User sets endpoint {string}")
    public void setEndpoint(String ep) {
        if (ep.contains("{id}")) {
            ep = ep.replace("{id}", "");
        }
        this.endpoint = ep;
    }
    @Given("User sets invalid payload")
    public void setInvalidPayload() {
        payload = "{}";
    }
    @Given("User sets payload")
    public void setPayload() {
        payload = "{ \"name\": \"John\", \"age\": 25 }";
    }

    @When("User sends POST request")
    public void sendPost() {
        apiPage.sendPostRequest(endpoint, payload);
    }

    @When("User sends GET request")
    public void sendGet() {
        apiPage.sendGetRequest(endpoint);
    }

    @When("User sends PUT request")
    public void sendPut() {
        payload = "{ \"name\": \"Updated John\", \"age\": 30 }";
        apiPage.sendPutRequest(endpoint, payload);
    }

    @When("User sends DELETE request")
    public void sendDelete() {
        apiPage.sendDeleteRequest(endpoint);
    }

    @Then("Response status code should be {int}")
    public void validateStatusCode(int code) {
        Assert.assertEquals(apiPage.getStatusCode(), code);
    }

    @Then("Response time should be less than {int} ms")
    public void validateResponseTime(int time) {
        Assert.assertTrue(apiPage.getResponseTime() < time);
    }

    @Then("Response should contain {string} with value {string}")
    public void validateBody(String key, String value) {
        JsonPath json = new JsonPath(apiPage.getResponseBody());
        Assert.assertEquals(json.getString(key), value);
    }
}