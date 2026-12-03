package com.api.f2;

import utilities.TestDataBuilder;

public class AssembleOutputPayload {
    private String requestId;
    private boolean validateData;

    public AssembleOutputPayload() {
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
