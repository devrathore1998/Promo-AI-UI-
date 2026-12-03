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
@Story("Top Cards KPI Metrics")
public class TopCardsKpiTest extends BaseApiTest {

    @Test
    @Description("Test TopCardsKpi endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testTopCardsKpiBasic() {
        logStep("Creating TopCardsKpi payload");
        String payload = new TopCardsKpiPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(MetricEndpoints.GET_TOP_CARDS_KPI);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
