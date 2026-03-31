package com.saucedemo.qa.tests.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;

/**
 * Base class for all API tests.
 * Provides a static factory method for building a RequestSpecBuilder
 * pre-loaded with shared config (content type, logging filters).
 * Subclasses call this to add their base URI and build a static final spec,
 * which is safe to share across threads in parallel="methods" mode.
 */
public abstract class ApiBaseTest {

    protected static RequestSpecBuilder baseSpec() {
        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter());
    }
}
