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
@Story("Promo Weekly Performance")
public class PromoWeeklyPerformanceChartTest extends BaseApiTest {

    @Test
    @Description("Test PromoWeeklyPerformanceChart endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testPromoWeeklyPerformanceChartBasic() {
        logStep("Creating PromoWeeklyPerformanceChart payload");
        String payload = new PromoWeeklyPerformanceChartPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(PromoEndpoints.GET_PROMO_DASHBOARD_WEEKLY);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
