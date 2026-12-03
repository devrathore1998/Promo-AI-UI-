package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2GateAConfirmAPI {

    @Test
    public void testF2GateAConfirm() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"run_id\": \"test_run_001\",\n" +
                "  \"gate_confirmation\": {\n" +
                "    \"confirmed\": true,\n" +
                "    \"confirmation_time\": \"2026-09-29T10:00:00Z\"\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_SCOPE_GATE_A_CONFIRM_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
