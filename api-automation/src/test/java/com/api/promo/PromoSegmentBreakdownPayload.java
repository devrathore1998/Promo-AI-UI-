package com.api.promo;

import utilities.TestDataBuilder;

public class PromoSegmentBreakdownPayload {
    private int eventId;
    private String segmentType;

    public PromoSegmentBreakdownPayload() {
        this(1);
    }

    public PromoSegmentBreakdownPayload(int eventId) {
        this.eventId = eventId;
        this.segmentType = "DEMOGRAPHIC";
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("segmentType", this.segmentType)
            .buildJson();
    }
}
