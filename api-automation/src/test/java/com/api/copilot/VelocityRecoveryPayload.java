package com.api.copilot;

import utilities.TestDataBuilder;

public class VelocityRecoveryPayload {
    private String productId;
    private String promoId;
    private int eventId;

    public VelocityRecoveryPayload() {
        this("PROD_001", "PROMO_001", 1);
    }

    public VelocityRecoveryPayload(String productId, String promoId, int eventId) {
        this.productId = productId;
        this.promoId = promoId;
        this.eventId = eventId;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("productId", this.productId)
            .addString("promoId", this.promoId)
            .addInteger("eventId", this.eventId)
            .buildJson();
    }
}
