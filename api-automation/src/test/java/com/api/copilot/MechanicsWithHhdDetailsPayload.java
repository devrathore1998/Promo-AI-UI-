package com.api.copilot;

import utilities.TestDataBuilder;

public class MechanicsWithHhdDetailsPayload {
    private int eventId;
    private int departmentId;
    private String ageGroup;
    private String incomeGroup;

    public MechanicsWithHhdDetailsPayload() {
        this(1, 1);
    }

    public MechanicsWithHhdDetailsPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.ageGroup = "ALL";
        this.incomeGroup = "ALL";
    }

    public MechanicsWithHhdDetailsPayload withAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
        return this;
    }

    public MechanicsWithHhdDetailsPayload withIncomeGroup(String incomeGroup) {
        this.incomeGroup = incomeGroup;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addString("ageGroup", this.ageGroup)
            .addString("incomeGroup", this.incomeGroup)
            .buildJson();
    }
}
