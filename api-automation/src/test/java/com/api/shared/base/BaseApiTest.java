package com.api.shared.base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.api.shared.clients.ApiClient;
import io.qameta.allure.Step;

/**
 * Base API Test Class
 * Provides common setup/teardown for all API tests
 */
public class BaseApiTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseApiTest.class);
    protected ApiClient apiClient;

    @BeforeMethod
    public void setup() {
        logger.info("=============== Setting up test ===============");
        apiClient = new ApiClient();
        logStep("Test setup completed");
    }

    @AfterMethod
    public void teardown() {
        logger.info("=============== Tearing down test ===============");
        logStep("Test teardown completed");
    }

    @Step("{message}")
    protected void logStep(String message) {
        logger.info(message);
    }

    protected void logInfo(String message) {
        logger.info(message);
    }

    protected void logError(String message) {
        logger.error(message);
    }

    public ApiClient getApiClient() {
        return apiClient;
    }
}
