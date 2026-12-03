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
 * Copilot Get Base Velocity Shelf Price API Tests
 * Tests for the Copilot Get Base Velocity Shelf Price endpoint
 */
@Feature("Copilot APIs")
@Story("Base Velocity Shelf Price Processing")
public class CopilotGetBaseVelocityShelfPriceAPI extends BaseTest {

    @Test
    @Description("Test Copilot Get Base Velocity Shelf Price API basic")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetBaseVelocityShelfPriceBasic() {
        logStep("Testing Copilot Get Base Velocity Shelf Price endpoint");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_BASE_VELOCITY_SHELF_PRICE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .printResponseBody();

        logInfo("Copilot Get Base Velocity Shelf Price basic test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Base Velocity Shelf Price API by product")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetBaseVelocityShelfPriceByProduct() {
        logStep("Creating Copilot Base Velocity Shelf Price payload");
        String payload = "{\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"upc\": \"123456789012\",\n" +
            "  \"includeHistorical\": true\n" +
            "}";

        logStep("Sending POST request to Copilot Get Base Velocity Shelf Price endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_BASE_VELOCITY_SHELF_PRICE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess();

        logInfo("Copilot Get Base Velocity Shelf Price by product test completed successfully");
    }

    @Test
    @Description("Test Copilot Get Base Velocity Shelf Price API by store")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotGetBaseVelocityShelfPriceByStore() {
        logStep("Testing Copilot Get Base Velocity Shelf Price by store");
        String payload = "{\n" +
            "  \"storeId\": \"STORE_001\",\n" +
            "  \"productId\": \"PROD_001\",\n" +
            "  \"priceType\": \"REGULAR\"\n" +
            "}";

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.COPILOT_GET_BASE_VELOCITY_SHELF_PRICE_ENDPOINT)
            .getResponse();

        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK);

        logInfo("Copilot Get Base Velocity Shelf Price by store test completed");
    }

    @Test
    @Description("Test Copilot Get Base Velocity Shelf Price API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testCopilotGetBaseVelocityShelfPriceEndpointConnectivity() {
        logStep("Testing Copilot Get Base Velocity Shelf Price endpoint connectivity");

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .post(APIConstants.COPILOT_GET_BASE_VELOCITY_SHELF_PRICE_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);


        logInfo("Copilot Get Base Velocity Shelf Price endpoint connectivity test completed");
    }
}
