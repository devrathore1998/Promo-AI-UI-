package com.api.metric;

import utilities.TestDataBuilder;

public class WeeklyPerformanceChartPayload {
    private String department;
    private int weeks;

    public WeeklyPerformanceChartPayload() {
        this.department = "ALL";
        this.weeks = 12;
    }

    public WeeklyPerformanceChartPayload withDepartment(String department) {
        this.department = department;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("department", this.department)
            .addInteger("weeks", this.weeks)
            .buildJson();
    }
}
