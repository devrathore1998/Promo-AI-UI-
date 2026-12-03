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

@Feature("QS Manager APIs")
@Story("QSManager Update Configuration")
public class QSManagerUpdateTest extends BaseApiTest {

    @Test
    @Description("Test QSManagerUpdate endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testQSManagerUpdateBasic() {
        logStep("Creating QSManagerUpdate payload");
        String payload = new QSManagerUpdatePayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(QSManagerEndpoints.UPDATE);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
