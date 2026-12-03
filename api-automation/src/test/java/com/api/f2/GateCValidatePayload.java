package com.api.f2;

import utilities.TestDataBuilder;

public class GateCValidatePayload {
    private String requestId;
    private boolean validateData;

    public GateCValidatePayload() {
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
