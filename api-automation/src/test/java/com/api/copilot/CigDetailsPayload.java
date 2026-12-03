package com.api.copilot;

import utilities.TestDataBuilder;

/**
 * CIG Details API Payload Builder
 * Constructs request payloads for Copilot Get CIG Details endpoint
 */
public class CigDetailsPayload {

    private int eventId;
    private int departmentId;
    private String cigType;
    private boolean includeMetrics;

    public CigDetailsPayload() {
        this(1, 1);
    }

    public CigDetailsPayload(int eventId, int departmentId) {
        this.eventId = eventId;
        this.departmentId = departmentId;
        this.cigType = "PROMO";
        this.includeMetrics = true;
    }

    public CigDetailsPayload withCigType(String cigType) {
        this.cigType = cigType;
        return this;
    }

    public CigDetailsPayload withIncludeMetrics(boolean includeMetrics) {
        this.includeMetrics = includeMetrics;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addInteger("departmentId", this.departmentId)
            .addString("cigType", this.cigType)
            .addBoolean("includeMetrics", this.includeMetrics)
            .buildJson();
    }
}
