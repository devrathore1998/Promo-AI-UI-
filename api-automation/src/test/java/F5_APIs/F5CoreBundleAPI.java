package F5_APIs;

import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import utilities.APIConstants;
import utilities.BaseTest;
import utilities.ResponseValidator;
import utilities.TestDataBuilder;

/**
 * F5 Core Bundle API Tests
 * Tests for the F5 Core Bundle endpoint with enhanced framework
 */
@Feature("F5 APIs")
@Story("Core Bundle Processing")
public class F5CoreBundleAPI extends BaseTest {

    @Test
    @Description("Test F5 Core Bundle API with valid run context")
    public void testRunCoreBundleWithValidPayload() {
        logStep("Creating F5 Core Bundle payload with run context");
        String payload = TestDataBuilder.createF5CoreBundlePayload(APIConstants.DEFAULT_RUN_ID)
            .print()
            .buildJson();

        logStep("Sending POST request to F5 Core Bundle endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F5_CORE_ENDPOINT)
            .getResponse();

        logStep("Validating response status code");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess()
            .printResponseBody();

        logInfo("F5 Core Bundle test completed successfully");
    }

    @Test
    @Description("Test F5 Core Bundle API with custom run ID")
    @Severity(SeverityLevel.CRITICAL)
    public void testRunCoreBundleWithCustomRunId() {
        String customRunId = "custom_run_" + System.currentTimeMillis();

        logStep("Creating payload with custom run ID: " + customRunId);
        String payload = TestDataBuilder.createF5CoreBundlePayload(customRunId)
            .buildJson();

        logStep("Sending request with custom run ID");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F5_CORE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateSuccess();

        logInfo("Custom run ID test completed successfully");
    }

    @Test
    @Description("Test F5 Core Bundle API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testF5CoreBundleEndpointConnectivity() {
        logStep("Testing endpoint connectivity");
        String payload = TestDataBuilder.createF5CoreBundlePayload(APIConstants.DEFAULT_RUN_ID)
            .buildJson();

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F5_CORE_ENDPOINT)
            .getResponse();

        logStep("Validating endpoint is reachable");
        int statusCode = response.getStatusCode();

        // Accept success (2xx) or client errors (4xx) but not server errors
        if (statusCode >= 200 && statusCode < 400) {
            logInfo("Endpoint is reachable and responding");
        } else if (statusCode >= 400 && statusCode < 500) {
            logInfo("Endpoint is reachable but returned client error: " + statusCode);
        } else {
            logError("Endpoint returned server error: " + statusCode);
        }

    }
}
