package utilities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.qameta.allure.Allure;
import io.restassured.RestAssured;

/**
 * Base Test Class - Common setup and teardown for all API tests
 * Provides utilities, logging, and configuration management
 */
public class BaseTest {

    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected APIClient apiClient;

    /**
     * Initialize before all tests in the class
     */
    @BeforeClass
    public void setUpClass() {
        logger.info("Setting up test class...");
        RestAssured.baseURI = APIConstants.BASE_URI;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        Allure.step("Test class initialization complete");
        logger.info("Test class setup completed. Base URI: {}", APIConstants.BASE_URI);
    }

    /**
     * Initialize before each test method
     */
    @BeforeMethod
    public void setUp() {
        logger.info("Setting up test method: {}", getTestMethodName());
        apiClient = new APIClient();
        Allure.step("Test method setup complete");
    }

    /**
     * Cleanup after each test method
     */
    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down test method: {}", getTestMethodName());
        if (apiClient != null) {
            apiClient.reset();
        }
        Allure.step("Test method teardown complete");
    }

    /**
     * Cleanup after all tests in the class
     */
    @AfterClass
    public void tearDownClass() {
        logger.info("Tearing down test class...");
        Allure.step("Test class cleanup complete");
    }

    /**
     * Get current test method name
     */
    protected String getTestMethodName() {
        return Thread.currentThread().getStackTrace()[2].getMethodName();
    }

    /**
     * Log a step in Allure report
     */
    protected void logStep(String step) {
        logger.info("Step: {}", step);
        Allure.step(step);
    }

    /**
     * Log info message with Allure attachment
     */
    protected void logInfo(String message) {
        logger.info(message);
        Allure.addAttachment("Info", "text/plain", message);
    }

    /**
     * Log error with Allure attachment
     */
    protected void logError(String error) {
        logger.error(error);
        Allure.addAttachment("Error", "text/plain", error);
    }

    /**
     * Get API Client for fluent API calls
     */
    protected APIClient getApiClient() {
        if (apiClient == null) {
            apiClient = new APIClient();
        }
        return apiClient;
    }
}
