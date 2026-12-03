package com.api.f5;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("F5 APIs")
@Story("Resolve Ladders")
public class ResolveLaddersTest extends BaseApiTest {

    @Test
    @Description("Test ResolveLadders endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testResolveLaddersBasic() {
        logStep("Creating ResolveLadders payload");
        String payload = new ResolveLaddersPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(F5Endpoints.RESOLVE_LADDERS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
