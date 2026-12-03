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
@Story("Gate B Preview")
public class GateBPreviewTest extends BaseApiTest {

    @Test
    @Description("Test GateBPreview endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGateBPreviewBasic() {
        logStep("Creating GateBPreview payload");
        String payload = new GateBPreviewPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(F2Endpoints.GATE_B_PREVIEW);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
