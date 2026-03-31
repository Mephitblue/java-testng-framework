package com.saucedemo.qa.tests.api;

import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * API tests against httpbin.org (https://httpbin.org) — a purpose-built HTTP
 * testing service. Covers status code assertions, request echoing, header
 * inspection, and basic authentication flows.
 */
public class AuthApiTest extends ApiBaseTest {

    private static final RequestSpecification SPEC = baseSpec()
            .setBaseUri("https://httpbin.org")
            .build();

    // ── Status code assertions ──────────────────────────────────────────────

    @Test(groups = {"api", "smoke"})
    public void getStatusEndpointReturns200() {
        given()
            .spec(SPEC)
        .when()
            .get("/status/200")
        .then()
            .statusCode(200);
    }

    @Test(groups = {"api", "negative"})
    public void getStatusEndpointReturns404() {
        given()
            .spec(SPEC)
        .when()
            .get("/status/404")
        .then()
            .statusCode(404);
    }

    @Test(groups = {"api", "negative"})
    public void getStatusEndpointReturns500() {
        given()
            .spec(SPEC)
        .when()
            .get("/status/500")
        .then()
            .statusCode(500);
    }

    // ── Request echo ────────────────────────────────────────────────────────

    @Test(groups = {"api", "smoke"})
    public void postBodyIsEchoedInResponse() {
        Map<String, String> body = new HashMap<>();
        body.put("username", "keith");
        body.put("role", "qa_engineer");

        given()
            .spec(SPEC)
            .body(body)
        .when()
            .post("/post")
        .then()
            .statusCode(200)
            .body("json.username", equalTo("keith"))
            .body("json.role", equalTo("qa_engineer"));
    }

    @Test(groups = {"api", "regression"})
    public void customRequestHeaderIsReflectedInResponse() {
        given()
            .spec(SPEC)
            .header("X-Test-Header", "RestAssuredPOC")
        .when()
            .get("/headers")
        .then()
            .statusCode(200)
            .body("headers.'X-Test-Header'", equalTo("RestAssuredPOC"));
    }

    // ── Basic authentication ─────────────────────────────────────────────────

    @Test(groups = {"api", "smoke"})
    public void validBasicAuthCredentialsReturn200() {
        given()
            .spec(SPEC)
            .auth().preemptive().basic("user", "passwd")
        .when()
            .get("/basic-auth/user/passwd")
        .then()
            .statusCode(200)
            .body("authenticated", equalTo(true))
            .body("user", equalTo("user"));
    }

    @Test(groups = {"api", "negative"})
    public void invalidBasicAuthCredentialsReturn401() {
        given()
            .spec(SPEC)
            .auth().preemptive().basic("user", "wrongpassword")
        .when()
            .get("/basic-auth/user/passwd")
        .then()
            .statusCode(401);
    }
}
