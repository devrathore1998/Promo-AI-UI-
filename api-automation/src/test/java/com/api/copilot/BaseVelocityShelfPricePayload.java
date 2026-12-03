package com.api.copilot;

import utilities.TestDataBuilder;

public class BaseVelocityShelfPricePayload {
    private String productId;
    private String storeId;
    private String priceType;
    private boolean includeHistorical;

    public BaseVelocityShelfPricePayload() {
        this("PROD_001", "STORE_001");
    }

    public BaseVelocityShelfPricePayload(String productId, String storeId) {
        this.productId = productId;
        this.storeId = storeId;
        this.priceType = "REGULAR";
        this.includeHistorical = true;
    }

    public BaseVelocityShelfPricePayload withPriceType(String priceType) {
        this.priceType = priceType;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("productId", this.productId)
            .addString("storeId", this.storeId)
            .addString("priceType", this.priceType)
            .addBoolean("includeHistorical", this.includeHistorical)
            .buildJson();
    }
}
