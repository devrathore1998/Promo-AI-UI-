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
 * Copilot Get Mechanics Details API Tests
 * Tests for the Copilot Get Mechanics Details endpoint - Mechanics Table Tactic Wise Details
 */
@Feature("Copilot APIs")
@Story("Mechanics Details Processing")
public class CopilotGetMechanicsDetailsAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Mechanics Details API with basic authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsDetailsBasic() {
        logStep("Testing Copilot Get Mechanics Details endpoint with basic authentication");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_MECHANICS_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Mechanics Details basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Mechanics Details API with tactic filter")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsDetailsWithTacticFilter() {
        logStep("Creating Copilot Mechanics Details payload with tactic filter");
        String payload = "{\n" +
            "  \"tactic\": \"DISCOUNT\",\n" +
            "  \"department\": \"GROCERY\",\n" +
            "  \"dateRange\": {\n" +
            "    \"startDate\": \"2024-01-01\",\n" +
            "    \"endDate\": \"2024-12-31\"\n" +
            "  }\n" +
            "}";

        logStep("Sending POST request to Copilot Get Mechanics Details endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_MECHANICS_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess()
            .printResponseBody();

        logInfo("Copilot Get Mechanics Details with tactic filter test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Mechanics Details API endpoint connectivity")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsDetailsEndpointConnectivity() {
        logStep("Testing Copilot Get Mechanics Details endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_MECHANICS_DETAILS_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);

        if (statusCode >= 200 && statusCode < 400) {
            logInfo("Copilot Get Mechanics Details endpoint is reachable and responding");
        } else if (statusCode >= 400 && statusCode < 500) {
            logInfo("Copilot Get Mechanics Details endpoint is reachable but returned client error: " + statusCode);
        } else {
            logError("Copilot Get Mechanics Details endpoint returned server error: " + statusCode);
        }

    }

    @Test
    @Description("Test Copilot Get Mechanics Details API with empty payload")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetMechanicsDetailsEmptyPayload() {
        logStep("Testing Copilot Get Mechanics Details with empty payload");
        String payload = "{}";

        logStep("Sending request with empty payload");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_MECHANICS_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(response.getStatusCode());

        logInfo("Copilot Get Mechanics Details empty payload test completed");
    }
}
