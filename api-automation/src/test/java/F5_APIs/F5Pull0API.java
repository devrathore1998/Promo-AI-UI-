package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F5Pull0API {

    @Test
    public void testF5Pull0Endpoint() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"category_ids\": [\n" +
                "    0\n" +
                "  ],\n" +
                "  \"division_ids\": [\n" +
                "    0\n" +
                "  ],\n" +
                "  \"banner_ids\": [\n" +
                "    0\n" +
                "  ]\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F5_PULL0_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
