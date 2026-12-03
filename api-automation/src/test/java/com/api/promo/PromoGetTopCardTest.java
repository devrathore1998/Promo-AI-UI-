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
@Story("Promo Dashboard Top Card")
public class PromoGetTopCardTest extends BaseApiTest {

    @Test
    @Description("Get Promo Top Card with event ID and division")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetPromoTopCard() {
        logStep("Creating Promo Top Card payload");
        String payload = new PromoTopCardPayload(1, "GROCERY").build();

        logStep("Sending POST request");
        Response response = getApiClient()
            .withBody(payload)
            .post(PromoEndpoints.GET_PROMO_DASHBOARD_TOP_CARD);

        logStep("Validating response");
        new ResponseValidator(response)
            .validateStatusCode(200)
            .printResponseBody();

        logInfo("Test completed successfully");
    }
}
