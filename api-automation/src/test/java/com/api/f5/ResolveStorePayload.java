package com.api.f5;

import utilities.TestDataBuilder;

public class ResolveStorePayload {
    private String requestId;
    private boolean validateData;

    public ResolveStorePayload() {
        this.requestId = "REQ_001";
        this.validateData = true;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("requestId", this.requestId)
            .addBoolean("validateData", this.validateData)
            .buildJson();
    }
}
