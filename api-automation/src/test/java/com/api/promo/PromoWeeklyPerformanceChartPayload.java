package com.api.promo;

import utilities.TestDataBuilder;

public class PromoWeeklyPerformanceChartPayload {
    private int eventId;
    private int weeks;

    public PromoWeeklyPerformanceChartPayload() {
        this(1);
    }

    public PromoWeeklyPerformanceChartPayload(int eventId) {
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
