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
@Story("Cross Division Year-over-Year Analysis")
public class CrossDivisionYoyTest extends BaseApiTest {

    @Test
    @Description("Test CrossDivisionYoy endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCrossDivisionYoyBasic() {
        logStep("Creating CrossDivisionYoy payload");
        String payload = new CrossDivisionYoyPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_CROSS_DIVISION_YOY);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
