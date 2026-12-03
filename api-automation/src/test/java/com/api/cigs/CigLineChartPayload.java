package com.api.cigs;

import utilities.TestDataBuilder;

public class CigLineChartPayload {
    private int eventId;
    private int weeks;

    public CigLineChartPayload() {
        this(1);
    }

    public CigLineChartPayload(int eventId) {
        this.eventId = eventId;
        this.weeks = 12;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("weeks", this.weeks)
            .buildJson();
    }
}
