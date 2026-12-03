package com.api.cigs;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import utilities.ResponseValidator;

import com.api.shared.base.BaseApiTest;

@Feature("CIGs APIs")
@Story("Get Promo Table Details")
public class CigPromoTableDetailsTest extends BaseApiTest {

    @Test
    @Description("Get CIG Promo Table Details")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetCigPromoTableDetails() {
        logStep("Creating CIG Promo Table Details payload");
        String payload = new CigPromoTableDetailsPayload(1, 1).build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_CIG_PROMO_TABLE_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }

    @Test
    @Description("Get CIG Promo Table Details with high velocity flag")
    @Severity(SeverityLevel.NORMAL)
    public void testGetCigPromoTableDetailsHighVelocity() {
        logStep("Creating CIG Promo Table Details payload with high velocity");
        String payload = new CigPromoTableDetailsPayload(1, 1)
            .withHighVelocity(true)
            .build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_CIG_PROMO_TABLE_DETAILS_HIGH_VELOCITY);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
