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
 * Copilot Get Category Financial Summary API Tests
 * Tests for the Copilot Get Category Financial Summary endpoint
 */
@Feature("Copilot APIs")
@Story("Category Financial Summary Processing")
public class CopilotGetCategoryFinancialSummaryAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Category Financial Summary API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCategoryFinancialSummaryBasic() {
        logStep("Testing Copilot Get Category Financial Summary endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_CATEGORY_FINANCIAL_SUMMARY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Category Financial Summary basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Category Financial Summary API by category")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCategoryFinancialSummaryByCategory() {
        logStep("Creating Copilot Category Financial Summary payload");
        String payload = "{\n" +
            "  \"category\": \"FRESH_PRODUCE\",\n" +
            "  \"metrics\": [\"REVENUE\", \"MARGIN\", \"VOLUME\"]\n" +
            "}";

        logStep("Sending POST request to Copilot Get Category Financial Summary endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CATEGORY_FINANCIAL_SUMMARY_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Category Financial Summary by category test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Category Financial Summary API with time period")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetCategoryFinancialSummaryWithTimePeriod() {
        logStep("Testing Copilot Get Category Financial Summary with time period");
        String payload = "{\n" +
            "  \"category\": \"FRESH_PRODUCE\",\n" +
            "  \"timePeriod\": \"QUARTER\",\n" +
            "  \"year\": 2024\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_CATEGORY_FINANCIAL_SUMMARY_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Category Financial Summary with time period test completed");
    }

    @Test
    @Description("Test Copilot Get Category Financial Summary API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetCategoryFinancialSummaryEndpointConnectivity() {
        logStep("Testing Copilot Get Category Financial Summary endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_CATEGORY_FINANCIAL_SUMMARY_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);

        logInfo("Copilot Get Category Financial Summary endpoint connectivity test completed");
    }
}
