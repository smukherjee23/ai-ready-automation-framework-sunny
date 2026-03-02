package com.sunny.framework.api.client;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    private final String baseUrl;

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public RequestSpecification req() {
        return RestAssured.given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .accept("application/json");
    }
}
