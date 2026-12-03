package com.api.copilot;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("Copilot APIs")
@Story("Base Velocity Shelf Price")
public class BaseVelocityShelfPriceTest extends BaseApiTest {

    @Test
    @Description("Test BaseVelocityShelfPrice endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testBaseVelocityShelfPriceBasic() {
        logStep("Creating BaseVelocityShelfPrice payload");
        String payload = new BaseVelocityShelfPricePayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_BASE_VELOCITY_SHELF_PRICE);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
