package com.api.f2;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("F2 APIs")
@Story("Scope Step Definition")
public class ScopeStepTest extends BaseApiTest {

    @Test
    @Description("Test ScopeStep endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testScopeStepBasic() {
        logStep("Creating ScopeStep payload");
        String payload = new ScopeStepPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(F2Endpoints.SCOPE_STEP);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
