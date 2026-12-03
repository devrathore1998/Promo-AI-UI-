package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2ListDepartmentsAPI {

    @Test
    public void testF2ListDepartments() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
        .when()
            .get(APIConstants.F2_RESOLVE_DEPARTMENTS_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
