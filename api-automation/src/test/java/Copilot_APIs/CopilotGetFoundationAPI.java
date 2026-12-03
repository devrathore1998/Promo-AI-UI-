package Copilot_APIs;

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

/**
 * Copilot Get Foundation API Tests
 * Tests for the Copilot Get Foundation endpoint - Foundation Metrics
 */
@Feature("Copilot APIs")
@Story("Foundation Metrics Processing")
public class CopilotGetFoundationAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Foundation API with basic authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetFoundationBasic() {
        logStep("Testing Copilot Get Foundation endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_FOUNDATION_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Foundation basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Foundation API with date range")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetFoundationWithDateRange() {
        logStep("Creating Copilot Foundation payload with date range");
        String payload = "{\n" +
            "  \"startDate\": \"2024-01-01\",\n" +
            "  \"endDate\": \"2024-12-31\",\n" +
            "  \"department\": \"GROCERY\"\n" +
            "}";

        logStep("Sending POST request to Copilot Get Foundation endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_FOUNDATION_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Foundation with date range test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Foundation API with aggregation level")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetFoundationWithAggregation() {
        logStep("Testing Copilot Get Foundation with aggregation");
        String payload = "{\n" +
            "  \"aggregation\": \"WEEKLY\",\n" +
            "  \"department\": \"GROCERY\"\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_FOUNDATION_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Foundation with aggregation test completed");
    }

    @Test
    @Description("Test Copilot Get Foundation API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetFoundationEndpointConnectivity() {
        logStep("Testing Copilot Get Foundation endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_FOUNDATION_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Foundation endpoint connectivity test completed");
    }
}
