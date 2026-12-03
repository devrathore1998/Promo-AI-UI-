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
@Story("Foundation Metrics")
public class FoundationTest extends BaseApiTest {

    @Test
    @Description("Test Foundation endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testFoundationBasic() {
        logStep("Creating Foundation payload");
        String payload = new FoundationPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_FOUNDATION);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
