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
@Story("Weekly Performance Tracking")
public class WeeklyPerformanceChartTest extends BaseApiTest {

    @Test
    @Description("Test WeeklyPerformanceChart endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testWeeklyPerformanceChartBasic() {
        logStep("Creating WeeklyPerformanceChart payload");
        String payload = new WeeklyPerformanceChartPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(MetricEndpoints.GET_WEEKLY_PERFORMANCE_CHART);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
