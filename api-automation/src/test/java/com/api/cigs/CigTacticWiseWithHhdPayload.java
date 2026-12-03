package com.api.cigs;

import utilities.TestDataBuilder;

public class CigTacticWiseWithHhdPayload {
    private int eventId;
    private int departmentId;
    private boolean includeHhd;
    private boolean includeTrips;

    public CigTacticWiseWithHhdPayload() {
        this(1, 1);
    }

    public CigTacticWiseWithHhdPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.includeHhd = true;
        this.includeTrips = true;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addBoolean("includeHhd", this.includeHhd)
            .addBoolean("includeTrips", this.includeTrips)
            .buildJson();
    }
}
