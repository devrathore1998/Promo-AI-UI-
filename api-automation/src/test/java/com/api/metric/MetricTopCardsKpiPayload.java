package com.api.metric;

import utilities.TestDataBuilder;

public class MetricTopCardsKpiPayload {
    private String metricType;
    private String timeFrame;

    public MetricTopCardsKpiPayload() {
        this.metricType = "KPI";
        this.timeFrame = "MONTHLY";
    }

    public String build() {
        return new TestDataBuilder()
            .addString("metricType", this.metricType)
            .addString("timeFrame", this.timeFrame)
            .buildJson();
    }
}
