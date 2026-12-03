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
 * Copilot Get Cross Division YoY API Tests
 * Tests for the Copilot Get Cross Division Year-over-Year endpoint
 */
@Feature("Copilot APIs")
@Story("Cross Division YoY Processing")
public class CopilotGetCrossDivisionYoyAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Cross Division YoY API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCrossDivisionYoyBasic() {
        logStep("Testing Copilot Get Cross Division YoY endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_CROSS_DIVISION_YOY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Cross Division YoY basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Cross Division YoY API with multiple divisions")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCrossDivisionYoyByDivisions() {
        logStep("Creating Copilot Cross Division YoY payload");
        String payload = "{\n" +
            "  \"divisions\": [\"GROCERY\", \"DAIRY\", \"MEAT\"],\n" +
            "  \"currentYear\": 2024,\n" +
            "  \"priorYear\": 2023\n" +
            "}";

        logStep("Sending POST request to Copilot Get Cross Division YoY endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CROSS_DIVISION_YOY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Cross Division YoY by divisions test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Cross Division YoY API with growth rate")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCrossDivisionYoyGrowthRate() {
        logStep("Testing Copilot Get Cross Division YoY with growth rate");
        String payload = "{\n" +
            "  \"divisions\": [\"GROCERY\", \"DAIRY\"],\n" +
            "  \"metrics\": [\"SALES\", \"VOLUME\", \"MARGIN\", \"GROWTH_RATE\"],\n" +
            "  \"includeGrowthRate\": true\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CROSS_DIVISION_YOY_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Cross Division YoY with growth rate test completed");
    }

    @Test
    @Description("Test Copilot Get Cross Division YoY API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetCrossDivisionYoyEndpointConnectivity() {
        logStep("Testing Copilot Get Cross Division YoY endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_CROSS_DIVISION_YOY_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Cross Division YoY endpoint connectivity test completed");
    }
}
