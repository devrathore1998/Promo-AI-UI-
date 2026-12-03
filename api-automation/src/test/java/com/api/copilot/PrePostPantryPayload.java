package com.api.copilot;

import utilities.TestDataBuilder;

public class PrePostPantryPayload {
    private String promoId;
    private int eventId;
    private int departmentId;

    public PrePostPantryPayload() {
        this("PROMO_001", 1, 1);
    }

    public PrePostPantryPayload(String promoId, int eventId, int departmentId) {
        this.promoId = promoId;
        this.eventId = eventId;
        this.departmentId = departmentId;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("promoId", this.promoId)
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .buildJson();
    }
}
