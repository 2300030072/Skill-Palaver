package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseAPI {

    protected RequestSpecification request;

    public void setup() {
        request = RestAssured.given()
                .baseUri("https://crudcrud.com/api/908fa134904642ed9522fb6b89a9f395")
                .header("Content-Type", "application/json");
    }
}