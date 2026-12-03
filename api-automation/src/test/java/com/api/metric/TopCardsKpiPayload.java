package com.api.metric;

import utilities.TestDataBuilder;

public class TopCardsKpiPayload {
    private String metricType;
    private String timeFrame;

    public TopCardsKpiPayload() {
        this.metricType = "KPI";
        this.timeFrame = "MONTHLY";
    }

    public TopCardsKpiPayload withMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("metricType", this.metricType)
            .addString("timeFrame", this.timeFrame)
            .buildJson();
    }
}
