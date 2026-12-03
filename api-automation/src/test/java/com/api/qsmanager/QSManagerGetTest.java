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
@Story("QSManager Get Configuration")
public class QSManagerGetTest extends BaseApiTest {

    @Test
    @Description("Test QSManagerGet endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testQSManagerGetBasic() {
        logStep("Creating QSManagerGet payload");
        String payload = new QSManagerGetPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(QSManagerEndpoints.GET);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
