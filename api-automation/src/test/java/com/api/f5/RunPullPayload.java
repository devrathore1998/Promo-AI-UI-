package com.api.f5;

import utilities.TestDataBuilder;

public class RunPullPayload {
    private String requestId;
    private boolean validateData;

    public RunPullPayload() {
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
