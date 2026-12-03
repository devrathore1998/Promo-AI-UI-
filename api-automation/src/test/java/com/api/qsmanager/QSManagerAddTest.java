package com.api.qsmanager;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;

import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("QSManager APIs")
@Story("QSManager Add Entry")
public class QSManagerAddTest extends BaseApiTest {

    @Test
    @Description("Add QS Manager configuration entry")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddQSManagerEntry() {
        logStep("Creating QSManager Add payload");
        String payload = new QSManagerAddPayload("test_key", "test_value")
            .withDescription("Test entry")
            .build();

        logStep("Sending POST request to QSManager Add endpoint");
        Response response = getApiClient()
            .withBody(payload)
            .post(QSManagerEndpoints.ADD);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
