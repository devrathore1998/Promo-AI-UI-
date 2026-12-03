package com.api.nationalwisecigs;

import utilities.TestDataBuilder;

public class TabularDetailsPayload {
    private String reportType;
    private String sortBy;

    public TabularDetailsPayload() {
        this.reportType = "SUMMARY";
        this.sortBy = "SALES";
    }

    public String build() {
        return new TestDataBuilder()
            .addString("reportType", this.reportType)
            .addString("sortBy", this.sortBy)
            .buildJson();
    }
}
