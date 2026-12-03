package com.api.copilot;

import utilities.TestDataBuilder;

public class PromoCadencePayload {
    private String productId;
    private int departmentId;
    private int eventId;

    public PromoCadencePayload() {
        this("PROD_001", 1, 1);
    }

    public PromoCadencePayload(String productId, int departmentId, int eventId) {
        this.productId = productId;
        this.departmentId = departmentId;
        this.eventId = eventId;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("productId", this.productId)
            .addInteger("departmentId", this.departmentId)
            .addInteger("eventId", this.eventId)
            .buildJson();
    }
}
