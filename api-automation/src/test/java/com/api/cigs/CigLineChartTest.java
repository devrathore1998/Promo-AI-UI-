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
@Story("Get Line Chart Data")
public class CigLineChartTest extends BaseApiTest {

    @Test
    @Description("Test CigLineChart endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCigLineChartBasic() {
        logStep("Creating CigLineChart payload");
        String payload = new CigLineChartPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_LINE_CHART);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
