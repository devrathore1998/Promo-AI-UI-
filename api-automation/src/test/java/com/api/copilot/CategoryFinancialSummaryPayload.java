package com.api.copilot;

import utilities.TestDataBuilder;
import java.util.Arrays;
import java.util.List;

public class CategoryFinancialSummaryPayload {
    private String category;
    private List<String> metrics;

    public CategoryFinancialSummaryPayload() {
        this("CIGARETTES");
    }

    public CategoryFinancialSummaryPayload(String category) {
        this.category = category;
        this.metrics = Arrays.asList("REVENUE", "MARGIN", "VOLUME");
    }

    public CategoryFinancialSummaryPayload withMetrics(List<String> metrics) {
        this.metrics = metrics;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("category", this.category)
            .addStringArray("metrics", this.metrics.toArray(new String[0]))
            .buildJson();
    }
}
