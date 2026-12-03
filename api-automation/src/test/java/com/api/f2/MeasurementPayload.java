package com.api.f2;

import utilities.TestDataBuilder;

public class MeasurementPayload {
    private String requestId;
    private boolean validateData;

    public MeasurementPayload() {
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
