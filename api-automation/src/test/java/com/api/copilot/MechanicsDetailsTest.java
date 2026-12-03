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
@Story("Mechanics Details")
public class MechanicsDetailsTest extends BaseApiTest {

    @Test
    @Description("Test MechanicsDetails endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testMechanicsDetailsBasic() {
        logStep("Creating MechanicsDetails payload");
        String payload = new MechanicsDetailsPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_MECHANICS_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
