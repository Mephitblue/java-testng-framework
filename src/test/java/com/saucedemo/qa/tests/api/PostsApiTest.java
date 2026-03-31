package com.saucedemo.qa.tests.api;

import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * API tests against JSONPlaceholder (https://jsonplaceholder.typicode.com).
 * Covers full CRUD operations on the /posts resource.
 *
 * RequestSpecification is a static final field — built once at class load time
 * and safely shared across parallel test method threads (RestAssured only reads
 * the spec in given().spec(), it never mutates the original).
 */
public class PostsApiTest extends ApiBaseTest {

    private static final RequestSpecification SPEC = baseSpec()
            .setBaseUri("https://jsonplaceholder.typicode.com")
            .build();

    @Test(groups = {"api", "smoke"})
    public void getAllPostsReturns200WithCorrectCount() {
        given()
            .spec(SPEC)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(100))
            .body("[0].userId", notNullValue())
            .body("[0].title", notNullValue());
    }

    @Test(groups = {"api", "smoke"})
    public void getPostByIdReturnsCorrectPost() {
        given()
            .spec(SPEC)
            .pathParam("id", 1)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", not(emptyString()));
    }

    @Test(groups = {"api", "regression"})
    public void createPostReturns201WithGeneratedId() {
        Map<String, Object> body = new HashMap<>();
        body.put("title", "API Test Post");
        body.put("body", "Created by RestAssured test");
        body.put("userId", 1);

        given()
            .spec(SPEC)
            .body(body)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("id", equalTo(101))   // JSONPlaceholder always returns 101 for new posts
            .body("title", equalTo("API Test Post"));
    }

    @Test(groups = {"api", "regression"})
    public void updatePostReturns200() {
        Map<String, Object> body = new HashMap<>();
        body.put("id", 1);
        body.put("title", "Updated Title");
        body.put("body", "Updated body");
        body.put("userId", 1);

        given()
            .spec(SPEC)
            .body(body)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated Title"));
    }

    @Test(groups = {"api", "regression"})
    public void deletePostReturns200() {
        given()
            .spec(SPEC)
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test(groups = {"api", "regression"})
    public void getPostsFilteredByUserIdReturnsSubset() {
        given()
            .spec(SPEC)
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(10))
            .body("userId", everyItem(equalTo(1)));
    }

    @Test(groups = {"api", "negative"})
    public void getNonExistentPostReturns404() {
        given()
            .spec(SPEC)
        .when()
            .get("/posts/9999")
        .then()
            .statusCode(404);
    }
}
