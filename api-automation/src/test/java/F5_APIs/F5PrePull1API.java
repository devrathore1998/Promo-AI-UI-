package F5_APIs;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import utilities.APIConstants;

public class F5PrePull1API {

    @Test
    public void testF5PrePull1Endpoint() {
        RestAssured.baseURI = APIConstants.BASE_URI;

        String jsonPayload = "{\n" +
                "  \"run_context\": {\n" +
                "    \"run_id\": \"" + APIConstants.DEFAULT_RUN_ID + "\",\n" +
                "    \"request\": {\n" +
                "      \"category_ids\": [0],\n" +
                "      \"division_ids\": [0],\n" +
                "      \"banner_ids\": [0]\n" +
                "    },\n" +
                "    \"resolution\": {\n" +
                "      \"gates\": [\n" +
                "        {\n" +
                "          \"gate\": \"Gate_1\",\n" +
                "          \"status\": \"PASS\",\n" +
                "          \"note\": \"Passed initial resolution gate\"\n" +
                "        }\n" +
                "      ],\n" +
                "      \"overall_status\": \"PASS\",\n" +
                "      \"category_ids\": [0],\n" +
                "      \"category_names\": [\"string\"],\n" +
                "      \"l3_nums\": [0],\n" +
                "      \"upc_count\": 0,\n" +
                "      \"l4_count\": 0,\n" +
                "      \"active_store_count\": 0,\n" +
                "      \"reference_store_count\": 0,\n" +
                "      \"threshold\": 0,\n" +
                "      \"division_descs\": [\"string\"],\n" +
                "      \"retailer_group_nms\": [\"string\"],\n" +
                "      \"window_fiscal\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"window_fiscal_py\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"window_promo\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"window_promo_h1\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"window_promo_h2\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"window_scan\": {\n" +
                "        \"week_ids\": [0],\n" +
                "        \"predicate_sql\": \"\",\n" +
                "        \"ranges\": [\n" +
                "          {\n" +
                "            \"year\": 0,\n" +
                "            \"range_lo\": 0,\n" +
                "            \"range_hi\": 0,\n" +
                "            \"weeks\": 0\n" +
                "          }\n" +
                "        ]\n" +
                "      },\n" +
                "      \"lookback_floor_week_id\": 0,\n" +
                "      \"inactive_window_weeks\": 12,\n" +
                "      \"weeks_select_sql\": \"string\",\n" +
                "      \"category_role\": \"string\",\n" +
                "      \"role_source\": \"string\",\n" +
                "      \"category_roles\": []\n" +
                "    },\n" +
                "    \"working_set\": {\n" +
                "      \"ranking\": [\n" +
                "        {\n" +
                "          \"sales_rank\": 0,\n" +
                "          \"cig_id\": 0,\n" +
                "          \"cig_desc\": \"string\",\n" +
                "          \"store_count\": 0,\n" +
                "          \"total_sales\": 0,\n" +
                "          \"total_units\": 0,\n" +
                "          \"avg_net_price\": 0,\n" +
                "          \"avg_shelf_price\": 0,\n" +
                "          \"price_per_oz\": 0,\n" +
                "          \"pct_of_category\": 0,\n" +
                "          \"cum_pct_of_top25\": 0,\n" +
                "          \"baseline_flag\": \"string\",\n" +
                "          \"premium_flag\": \"string\",\n" +
                "          \"oz_coverage_pct\": 0\n" +
                "        }\n" +
                "      ],\n" +
                "      \"upc_detail\": [\n" +
                "        {\n" +
                "          \"cig_rank\": 0,\n" +
                "          \"cig_id\": 0,\n" +
                "          \"cig_desc\": \"string\",\n" +
                "          \"upc_rank\": \"string\",\n" +
                "          \"manufacturer_name\": \"string\",\n" +
                "          \"brand_name\": \"string\",\n" +
                "          \"upc_dsc\": \"string\",\n" +
                "          \"item_dsc\": \"string\",\n" +
                "          \"size_dsc\": \"string\",\n" +
                "          \"std_size_dsc\": \"string\",\n" +
                "          \"upc_units\": 0,\n" +
                "          \"upc_sales\": 0,\n" +
                "          \"avg_net_price\": 0,\n" +
                "          \"avg_shelf_price\": 0,\n" +
                "          \"pct_of_cig\": 0\n" +
                "        }\n" +
                "      ],\n" +
                "      \"selection\": {\n" +
                "        \"cig_ids\": [0],\n" +
                "        \"rationale\": [\"string\"],\n" +
                "        \"excluded\": []\n" +
                "      }\n" +
                "    },\n" +
                "    \"pulls\": {}\n" +
                "  }\n" +
                "}";

        given()
            .auth().preemptive().basic(APIConstants.USERNAME, APIConstants.PASSWORD)
            .contentType(ContentType.JSON)
            .body(jsonPayload)
        .when()
            .post(APIConstants.F5_PREPULL1_ENDPOINT)
        .then()
            .log().all()
            .statusCode(APIConstants.HTTP_OK);
    }
}
