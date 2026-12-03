package com.api.cigs;

import utilities.TestDataBuilder;

public class CigBarChartPayload {
    private int eventId;
    private String chartType;

    public CigBarChartPayload() {
        this(1);
    }

    public CigBarChartPayload(int eventId) {
        this.eventId = eventId;
        this.chartType = "PERFORMANCE";
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("chartType", this.chartType)
            .buildJson();
    }
}
