package com.api.f5;

import utilities.TestDataBuilder;

public class ResolveProductPayload {
    private String requestId;
    private boolean validateData;

    public ResolveProductPayload() {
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
