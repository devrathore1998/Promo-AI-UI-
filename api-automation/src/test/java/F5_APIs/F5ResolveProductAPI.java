package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F5ResolveProductAPI {

    @Test
    public void testResolveProductLadderTerm() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"product_id\": 1,\n" +
                "  \"ladder_id\": \"ladder_001\",\n" +
                "  \"term_value\": \"term_001\"\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F5_RESOLVE_PRODUCT_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
