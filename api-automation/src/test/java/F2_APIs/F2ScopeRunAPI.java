package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2ScopeRunAPI {

    @Test
    public void testF2ScopeRun() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"run_id\": \"test_run_001\",\n" +
                "  \"scope_context\": {\n" +
                "    \"event_id\": 1,\n" +
                "    \"department_id\": 1,\n" +
                "    \"geography_id\": 1\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_SCOPE_RUN_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
