package com.api.cigs;

import utilities.TestDataBuilder;

public class CigVarianceDataPayload {
    private int eventId;
    private String varianceType;

    public CigVarianceDataPayload() {
        this(1);
    }

    public CigVarianceDataPayload(int eventId) {
        this.eventId = eventId;
        this.varianceType = "SALES";
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("varianceType", this.varianceType)
            .buildJson();
    }
}
