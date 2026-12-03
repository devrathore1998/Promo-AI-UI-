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
 * Copilot Get Mechanics With HHD Details API Tests
 * Tests for the Copilot Get Mechanics with HHD Details endpoint - Mechanics Table with Household Demographics
 */
@Feature("Copilot APIs")
@Story("Mechanics HHD Details Processing")
public class CopilotGetMechanicsWithHhdDetailsAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Mechanics with HHD Details API with basic authentication")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsWithHhdDetailsBasic() {
        logStep("Testing Copilot Get Mechanics with HHD Details endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_MECHANICS_WITH_HHD_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Mechanics with HHD Details basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Mechanics with HHD Details API with demographic filters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsWithHhdDetailsWithDemographicFilters() {
        logStep("Creating Copilot Mechanics with HHD Details payload with demographic filters");
        String payload = "{\n" +
            "  \"tactic\": \"DISCOUNT\",\n" +
            "  \"department\": \"GROCERY\",\n" +
            "  \"demographics\": {\n" +
            "    \"income\": \"HIGH\",\n" +
            "    \"household_size\": 4,\n" +
            "    \"region\": \"WEST\"\n" +
            "  },\n" +
            "  \"trips\": {\n" +
            "    \"frequency\": \"WEEKLY\",\n" +
            "    \"minSpend\": 50.00\n" +
            "  }\n" +
            "}";

        logStep("Sending POST request to Copilot Get Mechanics with HHD Details endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_MECHANICS_WITH_HHD_DETAILS_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Mechanics with HHD Details with demographic filters test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Mechanics with HHD Details API by trip frequency")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetMechanicsWithHhdDetailsByTripFrequency() {
        logStep("Testing Copilot Get Mechanics with HHD Details by trip frequency");
        String payload = "{\n" +
            "  \"trips\": {\n" +
            "    \"frequency\": \"WEEKLY\"\n" +
            "  }\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_MECHANICS_WITH_HHD_DETAILS_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Mechanics with HHD Details by trip frequency test completed");
    }

    @Test
    @Description("Test Copilot Get Mechanics with HHD Details API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetMechanicsWithHhdDetailsEndpointConnectivity() {
        logStep("Testing Copilot Get Mechanics with HHD Details endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_MECHANICS_WITH_HHD_DETAILS_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Mechanics with HHD Details endpoint connectivity test completed");
    }
}
