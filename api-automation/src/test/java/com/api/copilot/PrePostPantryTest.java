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
@Story("Pre-Post Pantry Analysis")
public class PrePostPantryTest extends BaseApiTest {

    @Test
    @Description("Test PrePostPantry endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testPrePostPantryBasic() {
        logStep("Creating PrePostPantry payload");
        String payload = new PrePostPantryPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_PRE_POST_PANTRY);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
