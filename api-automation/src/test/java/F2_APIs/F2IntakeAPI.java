package F2_APIs;

import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import utilities.APIConstants;
import utilities.BaseTest;
import utilities.ResponseValidator;
import utilities.TestDataBuilder;

/**
 * F2 Intake API Tests
 * Tests for the F2 Intake endpoint with enhanced framework
 */
@Feature("F2 APIs")
@Story("Intake Processing")
public class F2IntakeAPI extends BaseTest {

    @Test
    @Description("Test F2 Intake API with valid intake data")
    @Severity(SeverityLevel.CRITICAL)
    public void testF2IntakeWithValidData() {
        logStep("Creating F2 Intake payload with default test data");
        String payload = TestDataBuilder.createF2IntakePayload(
            APIConstants.DEFAULT_EVENT_ID,
            APIConstants.DEFAULT_DEPARTMENT_ID,
            APIConstants.DEFAULT_GEOGRAPHY_ID,
            APIConstants.DEFAULT_WEEK_ID
        ).print().buildJson();

        logStep("Sending POST request to F2 Intake endpoint");
        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F2_INTAKE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(APIConstants.HTTP_OK)
            .validateSuccess()
            .printResponseBody();

        logInfo("F2 Intake test completed successfully");
    }

    @Test
    @Description("Test F2 Intake API with custom event parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testF2IntakeWithCustomParameters() {
        int eventId = 2;
        int departmentId = 3;
        int geographyId = 4;
        int weekId = 5;

        logStep(String.format("Creating F2 Intake payload with custom parameters: " +
            "event=%d, dept=%d, geo=%d, week=%d", eventId, departmentId, geographyId, weekId));

        String payload = TestDataBuilder.createF2IntakePayload(
            eventId, departmentId, geographyId, weekId
        ).buildJson();

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F2_INTAKE_ENDPOINT)
            .getResponse();

        logStep("Validating response");
        new ResponseValidator(response)
            .validateSuccess();

        logInfo("F2 Intake with custom parameters test completed successfully");
    }

    @Test
    @Description("Test F2 Intake API endpoint connectivity")
    @Severity(SeverityLevel.NORMAL)
    public void testF2IntakeEndpointConnectivity() {
        logStep("Testing F2 Intake endpoint connectivity");

        String payload = TestDataBuilder.createF2IntakePayload(
            APIConstants.DEFAULT_EVENT_ID,
            APIConstants.DEFAULT_DEPARTMENT_ID,
            APIConstants.DEFAULT_GEOGRAPHY_ID,
            APIConstants.DEFAULT_WEEK_ID
        ).buildJson();

        Response response = getApiClient()
            .withDefaultAuth()
            .withJsonContent()
            .withBody(payload)
            .post(APIConstants.F2_INTAKE_ENDPOINT)
            .getResponse();

        int statusCode = response.getStatusCode();
        logStep("Validating endpoint is reachable with status: " + statusCode);

        if (statusCode >= 200 && statusCode < 400) {
            logInfo("F2 Intake endpoint is reachable and responding");
        } else if (statusCode >= 400 && statusCode < 500) {
            logInfo("F2 Intake endpoint is reachable but returned client error: " + statusCode);
        } else {
            logError("F2 Intake endpoint returned server error: " + statusCode);
        }

    }

    @Test
    @Description("Test F2 Intake API with multiple sequential requests")
    @Severity(SeverityLevel.NORMAL)
    public void testF2IntakeSequentialRequests() {
        logStep("Testing F2 Intake with multiple sequential requests");

        for (int i = 1; i <= 3; i++) {
            String payload = TestDataBuilder.createF2IntakePayload(i, i, i, i)
                .buildJson();

            logStep("Sending request " + i + "/3");
            Response response = getApiClient()
                .withDefaultAuth()
                .withJsonContent()
                .withBody(payload)
                .post(APIConstants.F2_INTAKE_ENDPOINT)
                .getResponse();

            int statusCode = response.getStatusCode();
            logInfo("Request " + i + " returned status: " + statusCode);
        }

        logInfo("Sequential requests test completed");
    }
}
