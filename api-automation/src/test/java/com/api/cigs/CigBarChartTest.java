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

@Feature("CIGS APIs")
@Story("Get Bar Chart Data")
public class CigBarChartTest extends BaseApiTest {

    @Test
    @Description("Test CigBarChart endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCigBarChartBasic() {
        logStep("Creating CigBarChart payload");
        String payload = new CigBarChartPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_BAR_CHART);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
