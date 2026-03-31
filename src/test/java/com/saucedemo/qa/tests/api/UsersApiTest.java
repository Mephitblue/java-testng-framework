package com.saucedemo.qa.tests.api;

import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * API tests against JSONPlaceholder /users (https://jsonplaceholder.typicode.com).
 * Covers listing, single-user retrieval, and query-param filtering.
 */
public class UsersApiTest extends ApiBaseTest {

    private static final RequestSpecification SPEC = baseSpec()
            .setBaseUri("https://jsonplaceholder.typicode.com")
            .build();

    @Test(groups = {"api", "smoke"})
    public void getAllUsersReturns200WithTenUsers() {
        given()
            .spec(SPEC)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("size()", equalTo(10))
            .body("[0].id", notNullValue())
            .body("[0].name", notNullValue())
            .body("[0].email", notNullValue());
    }

    @Test(groups = {"api", "smoke"})
    public void getUserByIdReturnsCorrectUser() {
        given()
            .spec(SPEC)
        .when()
            .get("/users/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("name", equalTo("Leanne Graham"))
            .body("username", equalTo("Bret"))
            .body("email", equalTo("Sincere@april.biz"));
    }

    @Test(groups = {"api", "regression"})
    public void filterUsersByUsernameReturnsOneUser() {
        given()
            .spec(SPEC)
            .queryParam("username", "Bret")
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("size()", equalTo(1))
            .body("[0].username", equalTo("Bret"));
    }

    @Test(groups = {"api", "regression"})
    public void getUserPostsReturnsCorrectSubset() {
        given()
            .spec(SPEC)
        .when()
            .get("/users/1/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(10))
            .body("userId", everyItem(equalTo(1)));
    }

    @Test(groups = {"api", "negative"})
    public void getNonExistentUserReturns404() {
        given()
            .spec(SPEC)
        .when()
            .get("/users/9999")
        .then()
            .statusCode(404);
    }
}
