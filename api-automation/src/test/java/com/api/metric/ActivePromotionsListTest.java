package com.api.metric;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("Metric APIs")
@Story("Active Promotions List")
public class ActivePromotionsListTest extends BaseApiTest {

    @Test
    @Description("Test ActivePromotionsList endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testActivePromotionsListBasic() {
        logStep("Creating ActivePromotionsList payload");
        String payload = new ActivePromotionsListPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(MetricEndpoints.GET_ACTIVE_PROMOTIONS_LIST);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
