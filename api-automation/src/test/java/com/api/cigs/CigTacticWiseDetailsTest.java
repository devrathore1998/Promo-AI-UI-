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
@Story("Get Tactic-Wise Details")
public class CigTacticWiseDetailsTest extends BaseApiTest {

    @Test
    @Description("Test CigTacticWiseDetails endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCigTacticWiseDetailsBasic() {
        logStep("Creating CigTacticWiseDetails payload");
        String payload = new CigTacticWiseDetailsPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_CIG_PAGE_CIG_TACTIC_WISE_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
