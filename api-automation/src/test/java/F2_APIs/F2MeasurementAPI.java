package F2_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F2MeasurementAPI {

    @Test
    public void testF2Measurement() {
        RestAssured.baseURI = APIConstants.BASE_URI;
        String measurementNumber = "1";

        String jsonPayload = "{\n" +
                "  \"run_id\": \"test_run_001\",\n" +
                "  \"measurement_number\": \"" + measurementNumber + "\",\n" +
                "  \"measurement_data\": {\n" +
                "    \"metric_type\": \"performance\",\n" +
                "    \"value\": 100\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F2_MEASUREMENT_ENDPOINT + "/" + measurementNumber)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
