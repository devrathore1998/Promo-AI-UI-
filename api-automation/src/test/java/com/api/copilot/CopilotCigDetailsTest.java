package com.api.copilot;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;

@Feature("Copilot APIs")
public class CopilotCigDetailsTest extends BaseApiTest {

    @Test
    @Description("Get CIG Details with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetCigDetailsBasic() {
        logStep("Creating CIG Details payload");
        String payload = new CigDetailsPayload(1, 1).build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_CIG_DETAILS);

        logInfo("Test completed successfully");
    }
}
