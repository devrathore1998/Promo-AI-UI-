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
@Story("Gate C Validation")
public class GateCValidateTest extends BaseApiTest {

    @Test
    @Description("Test GateCValidate endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testGateCValidateBasic() {
        logStep("Creating GateCValidate payload");
        String payload = new GateCValidatePayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(F2Endpoints.GATE_C_VALIDATE);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
