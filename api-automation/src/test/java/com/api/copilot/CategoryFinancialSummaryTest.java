package com.api.copilot;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("Copilot APIs")
@Story("Category Financial Summary")
public class CategoryFinancialSummaryTest extends BaseApiTest {

    @Test
    @Description("Test CategoryFinancialSummary endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testCategoryFinancialSummaryBasic() {
        logStep("Creating CategoryFinancialSummary payload");
        String payload = new CategoryFinancialSummaryPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(CopilotEndpoints.GET_CATEGORY_FINANCIAL_SUMMARY);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
