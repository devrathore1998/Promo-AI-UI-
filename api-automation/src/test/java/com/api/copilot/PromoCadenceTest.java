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
@Story("Promotional Cadence")
public class PromoCadenceTest extends BaseApiTest {

    @Test
    @Description("Test PromoCadence endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testPromoCadenceBasic() {
        logStep("Creating PromoCadence payload");
        String payload = new PromoCadencePayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_PROMO_CADENCE);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
