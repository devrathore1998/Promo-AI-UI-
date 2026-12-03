package com.api.cigs;

import utilities.TestDataBuilder;

public class CigTopCardsKpiPayload {
    private int eventId;
    private String metricType;

    public CigTopCardsKpiPayload() {
        this(1);
    }

    public CigTopCardsKpiPayload(int eventId) {
        this.eventId = eventId;
        this.metricType = "KPI";
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("metricType", this.metricType)
            .buildJson();
    }
}
