package com.api.nationalwisecigs;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("National Wise CIGS APIs")
@Story("Top 10 CIGs Per Division")
public class Top10CigsPerDivisionTest extends BaseApiTest {

    @Test
    @Description("Test Top10CigsPerDivision endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testTop10CigsPerDivisionBasic() {
        logStep("Creating Top10CigsPerDivision payload");
        String payload = new Top10CigsPerDivisionPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(NationalWiseCigsEndpoints.GET_TOP_10_CIGS_PER_DIVISION);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
