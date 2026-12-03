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
@Story("Get Top Cards KPI")
public class CigTopCardsKpiTest extends BaseApiTest {

    @Test
    @Description("Test CigTopCardsKpi endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCigTopCardsKpiBasic() {
        logStep("Creating CigTopCardsKpi payload");
        String payload = new CigTopCardsKpiPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CigsEndpoints.GET_CIG_PAGE_TOP_CARDS_KPI);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
