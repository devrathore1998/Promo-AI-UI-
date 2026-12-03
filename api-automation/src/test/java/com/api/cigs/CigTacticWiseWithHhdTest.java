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
@Story("Get Tactic-Wise Details with HHD")
public class CigTacticWiseWithHhdTest extends BaseApiTest {

    @Test
    @Description("Test CigTacticWiseWithHhd endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCigTacticWiseWithHhdBasic() {
        logStep("Creating CigTacticWiseWithHhd payload");
        String payload = new CigTacticWiseWithHhdPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_CIG_PAGE_CIG_TACTIC_WISE_WITH_HHD);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
