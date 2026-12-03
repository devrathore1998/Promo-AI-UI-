package com.api.cigs;

import utilities.TestDataBuilder;

public class CigPromoTableDetailsPayload {
    private int eventId;
    private int departmentId;
    private boolean highVelocity;

    public CigPromoTableDetailsPayload() {
        this(1, 1);
    }

    public CigPromoTableDetailsPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.highVelocity = false;
    }

    public CigPromoTableDetailsPayload withHighVelocity(boolean highVelocity) {
        this.highVelocity = highVelocity;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addBoolean("highVelocity", this.highVelocity)
            .buildJson();
    }
}
