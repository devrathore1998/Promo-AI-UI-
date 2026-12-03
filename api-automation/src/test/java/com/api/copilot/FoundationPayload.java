package com.api.copilot;

import utilities.TestDataBuilder;

public class FoundationPayload {
    private int eventId;
    private int departmentId;
    private int geographyId;
    private String startDate;
    private String endDate;

    public FoundationPayload() {
        this(1, 1, 1);
    }

    public FoundationPayload(int eventId, int departmentId, int geographyId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.geographyId = geographyId;
        this.startDate = "2024-01-01";
        this.endDate = "2024-12-31";
    }

    public FoundationPayload withDateRange(String startDate, String endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addInteger("geographyId", this.geographyId)
            .addString("startDate", this.startDate)
            .addString("endDate", this.endDate)
            .buildJson();
    }
}
