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
@Story("Metric Top Cards KPI Data")
public class MetricTopCardsKpiTest extends BaseApiTest {

    @Test
    @Description("Get Top Cards KPI with default metrics")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetTopCardsKpiBasic() {
        logStep("Creating Top Cards KPI payload");
        String payload = new MetricTopCardsKpiPayload().build();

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
