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

@Feature("National Wise CIGs APIs")
@Story("National Wise CIGs Tabular Details")
public class NationalWiseCigsTabularDetailsTest extends BaseApiTest {

    @Test
    @Description("Get National Wise CIGs Tabular Details")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetTabularDetails() {
        logStep("Creating Tabular Details payload");
        String payload = new TabularDetailsPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(NationalWiseCigsEndpoints.GET_TABULAR_DETAILS);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
