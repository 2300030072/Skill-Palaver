package pages;

import base.BaseAPI;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

public class ApiPage extends BaseAPI {

    private Response response;
    private static String storedId;

    public void sendPostRequest(String endpoint, String payload) {
        setup();
        response = request.body(payload).post(endpoint);

        JsonPath json = response.jsonPath();
        storedId = json.getString("_id");
    }

    public void sendGetRequest(String endpoint) {
        setup();
        response = request.get(endpoint);
    }

    public void sendPutRequest(String endpoint, String payload) {
        setup();
        response = request.body(payload).put(endpoint + "/" + storedId);
    }

    public void sendDeleteRequest(String endpoint) {
        setup();
        response = request.delete(endpoint + "/" + storedId);
    }

    public int getStatusCode() {
        return response.getStatusCode();
    }

    public long getResponseTime() {
        return response.getTime();
    }

    public String getResponseBody() {
        return response.getBody().asString();
    }

    public String getHeader(String key) {
        return response.getHeader(key);
    }
}