package com.api.shared.validators;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * HTTP Response Code Validator
 */
public class ResponseCodeValidator {

    private static final Logger logger = LoggerFactory.getLogger(ResponseCodeValidator.class);

    public static boolean isSuccess(Response response) {
        int statusCode = response.getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }

    public static boolean isClientError(Response response) {
        int statusCode = response.getStatusCode();
        return statusCode >= 400 && statusCode < 500;
    }

    public static boolean isServerError(Response response) {
        int statusCode = response.getStatusCode();
        return statusCode >= 500;
    }

    public static void validateStatusCode(Response response, int expectedCode) {
        int actualCode = response.getStatusCode();
        if (actualCode != expectedCode) {
            logger.error("Status code mismatch. Expected: {}, Actual: {}", expectedCode, actualCode);
            throw new AssertionError("Status code mismatch. Expected: " + expectedCode + ", Actual: " + actualCode);
        }
        logger.info("Status code validation passed: {}", expectedCode);
    }
}
