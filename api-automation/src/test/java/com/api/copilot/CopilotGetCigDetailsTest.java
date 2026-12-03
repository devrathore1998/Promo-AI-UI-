package com.api.copilot;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import utilities.ResponseValidator;

import com.api.shared.base.BaseApiTest;

@Feature("Copilot APIs")
@Story("CIG Details Processing")
public class CopilotGetCigDetailsTest extends BaseApiTest {

    @Test
    @Description("Get CIG Details with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetCigDetailsBasic() {
        logStep("Creating CIG Details payload");
        String payload = new CigDetailsPayload(1, 1).build();

        logStep("Sending POST request to Copilot Get CIG Details endpoint");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_CIG_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }

    @Test
    @Description("Get CIG Details with custom CIG type")
    @Severity(SeverityLevel.NORMAL)
    public void testGetCigDetailsWithCustomType() {
        logStep("Creating CIG Details payload with custom type");
        String payload = new CigDetailsPayload(1, 1)
            .withCigType("BUNDLE")
            .build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_CIG_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
