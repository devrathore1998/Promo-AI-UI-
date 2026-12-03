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
 * Copilot Get Velocity Recovery API Tests
 * Tests for the Copilot Get Velocity Recovery endpoint
 */
@Feature("Copilot APIs")
@Story("Velocity Recovery Processing")
public class CopilotGetVelocityRecoveryAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Velocity Recovery API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetVelocityRecoveryBasic() {
        logStep("Testing Copilot Get Velocity Recovery endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Velocity Recovery basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Velocity Recovery API by product")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetVelocityRecoveryByProduct() {
        logStep("Creating Copilot Velocity Recovery payload");
        String payload = "{\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"promoId\": \"PROMO_001\",\n" +
            "  \"recoveryPeriodDays\": 90\n" +
            "}";

        logStep("Sending POST request to Copilot Get Velocity Recovery endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Velocity Recovery by product test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Velocity Recovery API by tactic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetVelocityRecoveryByTactic() {
        logStep("Testing Copilot Get Velocity Recovery by tactic");
        String payload = "{\n" +
            "  \"tactic\": \"DISCOUNT\",\n" +
            "  \"department\": \"GROCERY\",\n" +
            "  \"minDiscountPercent\": 10,\n" +
            "  \"maxDiscountPercent\": 50\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Velocity Recovery by tactic test completed");
    }

    @Test
    @Description("Test Copilot Get Velocity Recovery API by household segment")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetVelocityRecoveryByHouseholdSegment() {
        logStep("Testing Copilot Get Velocity Recovery by household segment");
        String payload = "{\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"promoId\": \"PROMO_001\",\n" +
            "  \"householdSegment\": \"HIGH_VALUE\",\n" +
            "  \"includeSegmentComparison\": true\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Velocity Recovery by household segment test completed");
    }

    @Test
    @Description("Test Copilot Get Velocity Recovery API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetVelocityRecoveryEndpointConnectivity() {
        logStep("Testing Copilot Get Velocity Recovery endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Velocity Recovery endpoint connectivity test completed");
    }
}
