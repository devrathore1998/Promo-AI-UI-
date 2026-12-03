package com.api.promo;

import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import com.api.shared.base.BaseApiTest;
import utilities.ResponseValidator;

@Feature("Promo APIs")
@Story("Promo Store Cluster Details")
public class PromoStoreClusterDetailsTest extends BaseApiTest {

    @Test
    @Description("Test PromoStoreClusterDetails endpoint with default parameters")
    @Severity(SeverityLevel.CRITICAL)
    public void testPromoStoreClusterDetailsBasic() {
        logStep("Creating PromoStoreClusterDetails payload");
        String payload = new PromoStoreClusterDetailsPayload().build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(PromoEndpoints.GET_PROMO_DASHBOARD_STORE_CLUSTER);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
