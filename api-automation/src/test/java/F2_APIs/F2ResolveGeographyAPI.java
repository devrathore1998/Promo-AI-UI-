package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2ResolveGeographyAPI {

    @Test
    public void testF2ResolveGeography() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"geography_id\": 1,\n" +
                "  \"geography_name\": \"Test Geography\",\n" +
                "  \"store_count\": 100\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_RESOLVE_GEOGRAPHY_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
