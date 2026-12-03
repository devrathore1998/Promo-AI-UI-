package utilities;

import static io.restassured.RestAssured.given;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.qameta.allure.Allure;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * APIClient - Fluent API Builder for REST requests
 * Provides a fluent interface for building and executing API requests
 */
public class APIClient {

    private static final Logger logger = LoggerFactory.getLogger(APIClient.class);

    private RequestSpecification requestSpec;
    private String endpoint;
    private String method;
    private String requestBody;
    private Response response;

    public APIClient() {
        this.requestSpec = given();
        this.requestSpec.baseUri(APIConstants.BASE_URI);
        this.requestSpec.log().all();
        Allure.step("APIClient initialized");
    }

    /**
     * Set basic authentication
     */
    public APIClient withBasicAuth(String username, String password) {
        logger.info("Setting basic authentication for user: {}", username);
        requestSpec.auth().preemptive().basic(username, password);
        return this;
    }

    /**
     * Set default basic authentication from constants
     */
    public APIClient withDefaultAuth() {
        return withBasicAuth(APIConstants.USERNAME, APIConstants.PASSWORD);
    }

    /**
     * Set Bearer token authentication
     */
    public APIClient withBearerToken(String token) {
        logger.info("Setting bearer token authentication");
        requestSpec.header("Authorization", "Bearer " + token);
        return this;
    }

    /**
     * Set content type header
     */
    public APIClient withContentType(String contentType) {
        logger.info("Setting content type: {}", contentType);
        requestSpec.contentType(contentType);
        return this;
    }

    /**
     * Set default JSON content type
     */
    public APIClient withJsonContent() {
        return withContentType("application/json");
    }

    /**
     * Add custom header
     */
    public APIClient withHeader(String name, String value) {
        logger.info("Adding header: {} = {}", name, value);
        requestSpec.header(name, value);
        return this;
    }

    /**
     * Add query parameter
     */
    public APIClient withQueryParam(String name, String value) {
        logger.info("Adding query parameter: {} = {}", name, value);
        requestSpec.queryParam(name, value);
        return this;
    }

    /**
     * Add multiple query parameters
     */
    public APIClient withQueryParams(java.util.Map<String, String> params) {
        logger.info("Adding query parameters: {}", params);
        requestSpec.queryParams(params);
        return this;
    }

    /**
     * Add path parameter
     */
    public APIClient withPathParam(String name, String value) {
        logger.info("Adding path parameter: {} = {}", name, value);
        requestSpec.pathParam(name, value);
        return this;
    }

    /**
     * Set request body as string
     */
    public APIClient withBody(String body) {
        logger.info("Setting request body");
        this.requestBody = body;
        requestSpec.body(body);
        Allure.addAttachment("Request Body", "application/json", body);
        return this;
    }

    /**
     * Set request body from object (JSON serialized)
     */
    public APIClient withBody(Object body) {
        logger.info("Setting request body from object: {}", body.getClass().getSimpleName());
        this.requestBody = body.toString();
        requestSpec.body(body);
        return this;
    }

    /**
     * Set endpoint
     */
    public APIClient setEndpoint(String endpoint) {
        logger.info("Setting endpoint: {}", endpoint);
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Execute GET request
     */
    public APIClient get(String endpoint) {
        logRequest("GET", endpoint);
        this.endpoint = endpoint;
        this.method = "GET";
        this.response = requestSpec.get(endpoint);
        logResponse();
        return this;
    }

    /**
     * Execute POST request
     */
    public APIClient post(String endpoint) {
        logRequest("POST", endpoint);
        this.endpoint = endpoint;
        this.method = "POST";
        this.response = requestSpec.post(endpoint);
        logResponse();
        return this;
    }

    /**
     * Execute PUT request
     */
    public APIClient put(String endpoint) {
        logRequest("PUT", endpoint);
        this.endpoint = endpoint;
        this.method = "PUT";
        this.response = requestSpec.put(endpoint);
        logResponse();
        return this;
    }

    /**
     * Execute PATCH request
     */
    public APIClient patch(String endpoint) {
        logRequest("PATCH", endpoint);
        this.endpoint = endpoint;
        this.method = "PATCH";
        this.response = requestSpec.patch(endpoint);
        logResponse();
        return this;
    }

    /**
     * Execute DELETE request
     */
    public APIClient delete(String endpoint) {
        logRequest("DELETE", endpoint);
        this.endpoint = endpoint;
        this.method = "DELETE";
        this.response = requestSpec.delete(endpoint);
        logResponse();
        return this;
    }

    /**
     * Get response object
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Get response status code
     */
    public int getStatusCode() {
        return response.getStatusCode();
    }

    /**
     * Get response body as string
     */
    public String getResponseBody() {
        return response.getBody().asString();
    }

    /**
     * Get response body as JSON
     */
    public String getResponseBodyAsJson() {
        return response.getBody().prettyPrint();
    }

    /**
     * Get response header value
     */
    public String getResponseHeader(String headerName) {
        return response.getHeader(headerName);
    }

    /**
     * Validate response status code
     */
    public APIClient validateStatusCode(int expectedStatusCode) {
        logger.info("Validating status code. Expected: {}, Actual: {}", expectedStatusCode, getStatusCode());
        response.then().statusCode(expectedStatusCode);
        Allure.step("Status code validated: " + expectedStatusCode);
        return this;
    }

    /**
     * Validate response contains value
     */
    public APIClient validateContains(String jsonPath, String expectedValue) {
        logger.info("Validating response contains - Path: {}, Expected: {}", jsonPath, expectedValue);
        response.then().body(jsonPath, org.hamcrest.Matchers.containsString(expectedValue));
        Allure.step("Validated: " + jsonPath + " contains " + expectedValue);
        return this;
    }

    /**
     * Validate response equals value
     */
    public APIClient validateEquals(String jsonPath, Object expectedValue) {
        logger.info("Validating response equals - Path: {}, Expected: {}", jsonPath, expectedValue);
        response.then().body(jsonPath, org.hamcrest.Matchers.equalTo(expectedValue));
        Allure.step("Validated: " + jsonPath + " equals " + expectedValue);
        return this;
    }

    /**
     * Reset the client for new request
     */
    public void reset() {
        logger.info("Resetting APIClient");
        this.requestSpec = given();
        this.requestSpec.baseUri(APIConstants.BASE_URI);
        this.endpoint = null;
        this.method = null;
        this.requestBody = null;
        this.response = null;
    }

    /**
     * Private helper to log request details
     */
    private void logRequest(String method, String endpoint) {
        String message = String.format("%s %s", method, endpoint);
        logger.info("Executing request: {}", message);
        Allure.step("Request: " + message);
    }

    /**
     * Private helper to log response details
     */
    private void logResponse() {
        if (response != null) {
            String message = String.format("Response Status: %d", response.getStatusCode());
            logger.info(message);
            Allure.addAttachment("Response Status", "text/plain", String.valueOf(getStatusCode()));
            Allure.addAttachment("Response Body", "application/json", getResponseBodyAsJson());
        }
    }
}
