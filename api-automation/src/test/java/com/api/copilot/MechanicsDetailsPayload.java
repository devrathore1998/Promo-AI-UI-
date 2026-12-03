package com.api.copilot;

import utilities.TestDataBuilder;

public class MechanicsDetailsPayload {
    private int eventId;
    private int departmentId;
    private String tactic;
    private String dateRange;

    public MechanicsDetailsPayload() {
        this(1, 1);
    }

    public MechanicsDetailsPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.tactic = "DISCOUNT";
    }

    public MechanicsDetailsPayload withTactic(String tactic) {
        this.tactic = tactic;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addString("tactic", this.tactic)
            .buildJson();
    }
}
