package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F5ResolveLaddersAPI {

    @Test
    public void testGetLadders() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
        .when()
            .get(APIConstants.F5_RESOLVE_LADDERS_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }

    @Test
    public void testUpdateLadder() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"ladder_id\": \"ladder_001\",\n" +
                "  \"ladder_name\": \"Test Ladder\",\n" +
                "  \"status\": \"ACTIVE\"\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F5_RESOLVE_LADDERS_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
