package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2ScopeStepAPI {

    @Test
    public void testF2ScopeStep() {
        RestAssured.baseURI = APIConstants.BASE_URI;
        String stepNumber = "1";

        String jsonPayload = "{\n" +
                "  \"run_id\": \"test_run_001\",\n" +
                "  \"step_number\": \"" + stepNumber + "\",\n" +
                "  \"step_data\": {\n" +
                "    \"status\": \"ACTIVE\"\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_SCOPE_STEP_ENDPOINT + "/" + stepNumber)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
