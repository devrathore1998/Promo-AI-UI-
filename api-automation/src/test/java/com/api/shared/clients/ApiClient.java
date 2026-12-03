package com.api.shared.clients;

import io.restassured.response.Response;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.Base64;

/**
 * API Client - Fluent API for making HTTP requests
 */
public class ApiClient {

    private String baseUrl;
    private String username;
    private String password;
    private String body;
    private ContentType contentType;

    public ApiClient() {
        this.baseUrl = "https://promo-assistant-ai-uat.symphonyretailai.com/api";
        this.username = "promo_diag_svc";
        this.password = "pD!9xK#mRq2@Lv7nZw$4eY";
        this.contentType = ContentType.JSON;
    }

    public ApiClient withBaseUrl(String url) {
        this.baseUrl = url;
        return this;
    }

    public ApiClient withAuth(String username, String password) {
        this.username = username;
        this.password = password;
        return this;
    }

    public ApiClient withBody(String body) {
        this.body = body;
        return this;
    }

    public ApiClient withJsonContent() {
        this.contentType = ContentType.JSON;
        return this;
    }

    public Response post(String endpoint) {
        String url = baseUrl + endpoint;
        io.restassured.specification.RequestSpecification request = RestAssured
            .given()
            .auth().basic(username, password)
            .contentType(contentType);

        if (body != null) {
            request.body(body);
        }

        return request.post(url);
    }

    public Response get(String endpoint) {
        String url = baseUrl + endpoint;
        return RestAssured
            .given()
            .auth().basic(username, password)
            .contentType(contentType)
            .get(url);
    }

    public Response put(String endpoint) {
        String url = baseUrl + endpoint;
        io.restassured.specification.RequestSpecification request = RestAssured
            .given()
            .auth().basic(username, password)
            .contentType(contentType);

        if (body != null) {
            request.body(body);
        }

        return request.put(url);
    }

    public Response delete(String endpoint) {
        String url = baseUrl + endpoint;
        return RestAssured
            .given()
            .auth().basic(username, password)
            .contentType(contentType)
            .delete(url);
    }
}
