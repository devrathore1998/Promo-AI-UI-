package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2GateBPreviewAPI {

    @Test
    public void testF2GateBPreview() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"run_id\": \"test_run_001\",\n" +
                "  \"gate_b_parameters\": {\n" +
                "    \"preview_mode\": true,\n" +
                "    \"validation_level\": \"STANDARD\"\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_GATE_B_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
