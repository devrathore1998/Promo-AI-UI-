package com.api.promo;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("Promo APIs")
@Story("Promo Segment Breakdown")
public class PromoSegmentBreakdownTest extends BaseApiTest {

    @Test
    @Description("Test PromoSegmentBreakdown endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testPromoSegmentBreakdownBasic() {
        logStep("Creating PromoSegmentBreakdown payload");
        String payload = new PromoSegmentBreakdownPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(PromoEndpoints.GET_PROMO_DASHBOARD_SEGMENT);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
