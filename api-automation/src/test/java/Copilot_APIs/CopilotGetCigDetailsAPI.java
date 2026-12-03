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
import utilities.TestDataBuilder;

/**
 * Copilot Get CIG Details API Tests
 * Tests for the Copilot Get CIG Details endpoint - Mechanics Table Promo Details
 */
@Feature("Copilot APIs")
@Story("CIG Details Processing")
public class CopilotGetCigDetailsAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get CIG Details API with basic authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCigDetailsBasic() {
        logStep("Testing Copilot Get CIG Details endpoint with basic authentication");

        String payload = new TestDataBuilder()
            .addInteger("eventId", APIConstants.DEFAULT_EVENT_ID)
            .addInteger("departmentId", APIConstants.DEFAULT_DEPARTMENT_ID)
            .buildJson();

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CIG_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get CIG Details basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get CIG Details API with valid promo payload")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCigDetailsWithPromoData() {
        logStep("Creating Copilot CIG Details payload with promo data");
        String payload = "{\n" +
            "  \"promoId\": \"PROMO_001\",\n" +
            "  \"department\": \"GROCERY\",\n" +
            "  \"filters\": {}\n" +
            "}";

        logStep("Sending POST request to Copilot Get CIG Details endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CIG_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess()
            .printResponseBody();

        logInfo("Copilot Get CIG Details with promo data test completed successfully");
    }

    @Test
    @Description("Test Copilot Get CIG Details API endpoint connectivity")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCigDetailsEndpointConnectivity() {
        logStep("Testing Copilot Get CIG Details endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_CIG_DETAILS_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);

        if (statusCode >= 200 && statusCode < 400) {
            logInfo("Copilot Get CIG Details endpoint is reachable and responding");
        } else if (statusCode >= 400 && statusCode < 500) {
            logInfo("Copilot Get CIG Details endpoint is reachable but returned client error: " + statusCode);
        } else {
            logError("Copilot Get CIG Details endpoint returned server error: " + statusCode);
        }
    }

    @Test
    @Description("Test Copilot Get CIG Details API with multiple sequential requests")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetCigDetailsSequentialRequests() {
        logStep("Testing Copilot Get CIG Details with multiple sequential requests");

        for (int i = 1; i <= 3; i++) {
            String payload = "{\n" +
                "  \"promoId\": \"PROMO_00" + i + "\",\n" +
                "  \"department\": \"GROCERY\"\n" +
                "}";

            logStep("Sending request " + i + "/3");
            Response response = getApiClient()
                .withDefaultAuth()
                .withJsonContent()
                .withBody(payload)
                .post(APIConstants.COPILOT_GET_CIG_DETAILS_ENDPOINT)
                .getResponse();

            int statusCode = response.getStatusCode();
            logInfo("Request " + i + " returned status: " + statusCode);
        }

        logInfo("Sequential requests test completed");
    }
}
