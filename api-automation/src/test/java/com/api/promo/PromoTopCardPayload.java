package com.api.promo;

import utilities.TestDataBuilder;

public class PromoTopCardPayload {
    private int eventId;
    private String division;

    public PromoTopCardPayload() {
        this(1, "ALL");
    }

    public PromoTopCardPayload(int eventId, String division) {
        this.eventId = eventId;
        this.division = division;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("division", this.division)
            .buildJson();
    }
}
