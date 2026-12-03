package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2ResolveLaddersAPI {

    @Test
    public void testF2ResolveLadders() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
        .when()
            .get(APIConstants.F2_RESOLVE_LADDERS_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
