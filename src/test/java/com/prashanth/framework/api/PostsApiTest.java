package com.prashanth.framework.api;

import com.prashanth.framework.config.TestConfig;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Tag("api")
class PostsApiTest {

    @BeforeEach
    void configureApi() {
        RestAssured.baseURI = TestConfig.apiBaseUrl();
    }

    @Test
    void shouldReturnPostById() {
        given()
            .when()
            .get("/posts/1")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("title", not(emptyOrNullString()))
            .body("userId", notNullValue());
    }

    @Test
    void shouldCreatePost() {
        String requestBody = "{\n" +
            "  \"title\": \"automation framework\",\n" +
            "  \"body\": \"sample api validation\",\n" +
            "  \"userId\": 1\n" +
            "}";

        given()
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/posts")
            .then()
            .statusCode(201)
            .body("title", equalTo("automation framework"))
            .body("body", equalTo("sample api validation"));
    }
}
