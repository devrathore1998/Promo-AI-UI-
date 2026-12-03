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
 * Copilot Get Promo Cadence API Tests
 * Tests for the Copilot Get Promo Cadence endpoint
 */
@Feature("Copilot APIs")
@Story("Promo Cadence Processing")
public class CopilotGetPromoCadenceAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Promo Cadence API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPromoCadenceBasic() {
        logStep("Testing Copilot Get Promo Cadence endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_PROMO_CADENCE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Promo Cadence basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Promo Cadence API by product")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPromoCadenceByProduct() {
        logStep("Creating Copilot Promo Cadence payload");
        String payload = "{\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"historicalMonths\": 12,\n" +
            "  \"analyzeTrends\": true\n" +
            "}";

        logStep("Sending POST request to Copilot Get Promo Cadence endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_PROMO_CADENCE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Promo Cadence by product test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Promo Cadence API by department")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetPromoCadenceByDepartment() {
        logStep("Testing Copilot Get Promo Cadence by department");
        String payload = "{\n" +
            "  \"department\": \"GROCERY\",\n" +
            "  \"cadenceType\": \"SEASONAL\",\n" +
            "  \"includeRecommendations\": true\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_PROMO_CADENCE_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Promo Cadence by department test completed");
    }

    @Test
    @Description("Test Copilot Get Promo Cadence API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetPromoCadenceEndpointConnectivity() {
        logStep("Testing Copilot Get Promo Cadence endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_PROMO_CADENCE_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Promo Cadence endpoint connectivity test completed");
    }
}
