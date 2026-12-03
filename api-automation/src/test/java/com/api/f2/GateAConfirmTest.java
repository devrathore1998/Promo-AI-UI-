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
@Story("Gate A Confirmation")
public class GateAConfirmTest extends BaseApiTest {

    @Test
    @Description("Test GateAConfirm endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGateAConfirmBasic() {
        logStep("Creating GateAConfirm payload");
        String payload = new GateAConfirmPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(F2Endpoints.GATE_A_CONFIRM);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
