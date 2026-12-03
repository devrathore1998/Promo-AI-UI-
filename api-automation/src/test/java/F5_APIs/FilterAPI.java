package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class FilterAPI {

    @Test
    public void testGetFilters() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonBody = "{\n" +
                "  \"by\": \"cig\",\n" +
                "  \"filters\": {\n" +
                "    \"banner\": [],\n" +
                "    \"brand\": [],\n" +
                "    \"category\": [],\n" +
                "    \"cig_id\": [],\n" +
                "    \"division\": [],\n" +
                "    \"manufacturer\": [],\n" +
                "    \"state\": [],\n" +
                "    \"time\": 1\n" +
                "  },\n" +
                "  \"page\": 1,\n" +
                "  \"pageSize\": 50,\n" +
                "  \"search_text\": \"\"\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonBody)
        .when()
            .post(APIConstants.FILTERS_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
