package framework.api;

import framework.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {

    private ApiClient() {}

    public static RequestSpecification baseRequest() {
        RestAssured.baseURI = ConfigReader.getProperty("apiBaseUrl");
        return RestAssured.given().header("Content-Type", "application/json");
    }
}
