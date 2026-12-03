package utilities;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

/**
 * ResponseValidator - Utility class for validating API responses
 * Provides methods for common response validations
 */
public class ResponseValidator {

    private static final Logger logger = LoggerFactory.getLogger(ResponseValidator.class);
    private Response response;

    public ResponseValidator(Response response) {
        this.response = response;
    }

    /**
     * Validate status code
     */
    public ResponseValidator validateStatusCode(int expectedCode) {
        int actualCode = response.getStatusCode();
        logger.info("Validating Status Code. Expected: {}, Actual: {}", expectedCode, actualCode);

        if (actualCode == expectedCode) {
            logValidationSuccess("Status code is " + expectedCode);
        } else {
            String error = String.format("Status code mismatch. Expected: %d, Actual: %d", expectedCode, actualCode);
            logValidationFailure(error);

            // Auto-print response body on status code mismatch for debugging
            logger.error("=== ERROR RESPONSE BODY ===");
            try {
                String rawBody = response.getBody().asString();
                if (rawBody.length() > 50000) {
                    logger.error("Response body too large ({} bytes), skipping pretty-print", rawBody.length());
                    logger.error("First 500 chars: {}", rawBody.substring(0, Math.min(500, rawBody.length())));
                } else {
                    String body = response.getBody().prettyPrint();
                    logger.error("Response Body:\n{}", body);
                    Allure.addAttachment("Error Response Body", "application/json", body);
                }
            } catch (Exception e) {
                logger.error("Could not parse response body: {}", e.getMessage());
            }
            logger.error("=== END ERROR RESPONSE ===");

            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate response is successful (2xx status code)
     */
    public ResponseValidator validateSuccess() {
        int statusCode = response.getStatusCode();
        if (statusCode >= 200 && statusCode < 300) {
            logValidationSuccess("Response is successful (2xx status code)");
        } else {
            String error = "Response is not successful. Status code: " + statusCode;
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate response contains JSON path
     */
    public ResponseValidator validateJsonPathExists(String jsonPath) {
        logger.info("Validating JSON path exists: {}", jsonPath);
        try {
            Object value = response.jsonPath().get(jsonPath);
            if (value != null) {
                logValidationSuccess("JSON path exists: " + jsonPath + " = " + value);
            } else {
                String error = "JSON path does not exist or is null: " + jsonPath;
                logValidationFailure(error);
                throw new AssertionError(error);
            }
        } catch (IllegalArgumentException e) {
            String error = "JSON path not found: " + jsonPath;
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate JSON path value equals expected value
     */
    public ResponseValidator validateJsonPathValue(String jsonPath, Object expectedValue) {
        logger.info("Validating JSON path value. Path: {}, Expected: {}", jsonPath, expectedValue);
        Object actualValue = response.jsonPath().get(jsonPath);

        if (actualValue != null && actualValue.equals(expectedValue)) {
            logValidationSuccess("JSON path value matches. Path: " + jsonPath + " = " + expectedValue);
        } else {
            String error = String.format("JSON path value mismatch. Path: %s, Expected: %s, Actual: %s",
                                        jsonPath, expectedValue, actualValue);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate JSON path value contains substring
     */
    public ResponseValidator validateJsonPathContains(String jsonPath, String expectedSubstring) {
        logger.info("Validating JSON path contains. Path: {}, Contains: {}", jsonPath, expectedSubstring);
        Object actualValue = response.jsonPath().get(jsonPath);

        if (actualValue != null && actualValue.toString().contains(expectedSubstring)) {
            logValidationSuccess("JSON path contains substring. Path: " + jsonPath + " contains " + expectedSubstring);
        } else {
            String error = String.format("JSON path does not contain substring. Path: %s, Value: %s, Contains: %s",
                                        jsonPath, actualValue, expectedSubstring);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate header exists
     */
    public ResponseValidator validateHeaderExists(String headerName) {
        logger.info("Validating header exists: {}", headerName);
        String headerValue = response.getHeader(headerName);

        if (headerValue != null) {
            logValidationSuccess("Header exists: " + headerName + " = " + headerValue);
        } else {
            String error = "Header does not exist: " + headerName;
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate header value
     */
    public ResponseValidator validateHeaderValue(String headerName, String expectedValue) {
        logger.info("Validating header value. Header: {}, Expected: {}", headerName, expectedValue);
        String actualValue = response.getHeader(headerName);

        if (actualValue != null && actualValue.equals(expectedValue)) {
            logValidationSuccess("Header value matches. " + headerName + " = " + expectedValue);
        } else {
            String error = String.format("Header value mismatch. Header: %s, Expected: %s, Actual: %s",
                                        headerName, expectedValue, actualValue);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate response time
     */
    public ResponseValidator validateResponseTime(long maxTimeInMs) {
        long actualTime = response.getTime();
        logger.info("Validating response time. Max: {}ms, Actual: {}ms", maxTimeInMs, actualTime);

        if (actualTime <= maxTimeInMs) {
            logValidationSuccess("Response time is within limit: " + actualTime + "ms");
        } else {
            String error = String.format("Response time exceeds limit. Max: %dms, Actual: %dms", maxTimeInMs, actualTime);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate JSON array contains element
     */
    public ResponseValidator validateArrayContains(String jsonPath, Object expectedElement) {
        logger.info("Validating array contains. Path: {}, Element: {}", jsonPath, expectedElement);
        List<Object> arrayValue = response.jsonPath().getList(jsonPath);

        if (arrayValue != null && arrayValue.contains(expectedElement)) {
            logValidationSuccess("Array contains element. Path: " + jsonPath + " contains " + expectedElement);
        } else {
            String error = String.format("Array does not contain element. Path: %s, Element: %s", jsonPath, expectedElement);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate JSON array size
     */
    public ResponseValidator validateArraySize(String jsonPath, int expectedSize) {
        logger.info("Validating array size. Path: {}, Expected size: {}", jsonPath, expectedSize);
        List<Object> arrayValue = response.jsonPath().getList(jsonPath);
        int actualSize = arrayValue != null ? arrayValue.size() : 0;

        if (actualSize == expectedSize) {
            logValidationSuccess("Array size matches. Path: " + jsonPath + " size = " + expectedSize);
        } else {
            String error = String.format("Array size mismatch. Path: %s, Expected: %d, Actual: %d", jsonPath, expectedSize, actualSize);
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Validate response has key
     */
    public ResponseValidator validateHasKey(String key) {
        logger.info("Validating response has key: {}", key);
        Map<String, Object> responseBody = response.jsonPath().getMap("$");

        if (responseBody.containsKey(key)) {
            logValidationSuccess("Response has key: " + key);
        } else {
            String error = "Response does not have key: " + key;
            logValidationFailure(error);
            throw new AssertionError(error);
        }
        return this;
    }

    /**
     * Print response body for debugging
     */
    public ResponseValidator printResponseBody() {
        String body = response.getBody().prettyPrint();
        logger.info("Response Body:\n{}", body);
        Allure.addAttachment("Response Body (Debug)", "application/json", body);
        return this;
    }

    /**
     * Get underlying response object
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Private helper to log validation success
     */
    private void logValidationSuccess(String message) {
        logger.info("✓ Validation passed: {}", message);
        Allure.step("✓ " + message);
    }

    /**
     * Private helper to log validation failure
     */
    private void logValidationFailure(String message) {
        logger.error("✗ Validation failed: {}", message);
        Allure.addAttachment("Validation Error", "text/plain", message);
    }
}
