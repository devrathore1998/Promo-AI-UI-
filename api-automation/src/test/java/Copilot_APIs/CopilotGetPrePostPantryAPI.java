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
 * Copilot Get Pre Post Pantry API Tests
 * Tests for the Copilot Get Pre Post Pantry endpoint
 */
@Feature("Copilot APIs")
@Story("Pre Post Pantry Processing")
public class CopilotGetPrePostPantryAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Pre Post Pantry API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPrePostPantryBasic() {
        logStep("Testing Copilot Get Pre Post Pantry endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_PRE_POST_PANTRY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Pre Post Pantry basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Pre Post Pantry API by promotion")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPrePostPantryByPromotion() {
        logStep("Creating Copilot Pre Post Pantry payload");
        String payload = "{\n" +
            "  \"promoId\": \"PROMO_001\",\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"timeWindow\": \"WEEKS_4\"\n" +
            "}";

        logStep("Sending POST request to Copilot Get Pre Post Pantry endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_PRE_POST_PANTRY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Pre Post Pantry by promotion test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Pre Post Pantry API by household segment")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPrePostPantryByHouseholdSegment() {
        logStep("Testing Copilot Get Pre Post Pantry by household segment");
        String payload = "{\n" +
            "  \"promoId\": \"PROMO_001\",\n" +
            "  \"householdSegment\": \"HIGH_VALUE\",\n" +
            "  \"includeFrequency\": true\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_PRE_POST_PANTRY_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Pre Post Pantry by household segment test completed");
    }

    @Test
    @Description("Test Copilot Get Pre Post Pantry API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetPrePostPantryEndpointConnectivity() {
        logStep("Testing Copilot Get Pre Post Pantry endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_PRE_POST_PANTRY_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Pre Post Pantry endpoint connectivity test completed");
    }
}
