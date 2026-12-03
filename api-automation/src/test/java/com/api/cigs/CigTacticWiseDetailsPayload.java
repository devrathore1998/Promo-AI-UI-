package com.api.cigs;

import utilities.TestDataBuilder;

public class CigTacticWiseDetailsPayload {
    private int eventId;
    private int departmentId;

    public CigTacticWiseDetailsPayload() {
        this(1, 1);
    }

    public CigTacticWiseDetailsPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .buildJson();
    }
}
