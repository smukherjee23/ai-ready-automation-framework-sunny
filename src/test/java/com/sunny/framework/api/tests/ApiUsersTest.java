package com.sunny.framework.api.tests;

import com.sunny.framework.config.ConfigLoader;
import com.sunny.framework.config.FrameworkConfig;
import com.sunny.framework.api.client.ApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiUsersTest {

    @Test
    public void validateUsersListReturns200AndHasData() {
        FrameworkConfig cfg = ConfigLoader.load();
        ApiClient client = new ApiClient(cfg.baseUrlApi());

        Response res = client.req()
                .queryParam("page", 2)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract().response();

        int dataSize = res.jsonPath().getList("data").size();
        Assert.assertTrue(dataSize > 0, "Expected users data but found none.");
    }
}
