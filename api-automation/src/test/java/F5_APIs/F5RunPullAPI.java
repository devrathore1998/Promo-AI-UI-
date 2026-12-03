package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F5RunPullAPI {

    @Test
    public void testRunPull() {
        RestAssured.baseURI = APIConstants.BASE_URI;
        int pullNumber = APIConstants.DEFAULT_PULL_NUMBER;

        String jsonPayload = "{\n" +
                "  \"pull_number\": " + pullNumber + "\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F5_RUN_PULL_ENDPOINT + "/" + pullNumber)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
