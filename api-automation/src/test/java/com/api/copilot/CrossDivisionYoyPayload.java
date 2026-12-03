package com.api.copilot;

import utilities.TestDataBuilder;
import java.util.Arrays;
import java.util.List;

public class CrossDivisionYoyPayload {
    private List<String> divisions;
    private int currentYear;
    private int priorYear;

    public CrossDivisionYoyPayload() {
        this(2024, 2023);
    }

    public CrossDivisionYoyPayload(int currentYear, int priorYear) {
        this.divisions = Arrays.asList("GROCERY", "DAIRY", "MEAT");
        this.currentYear = currentYear;
        this.priorYear = priorYear;
    }

    public CrossDivisionYoyPayload withDivisions(List<String> divisions) {
        this.divisions = divisions;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addStringArray("divisions", this.divisions.toArray(new String[0]))
            .addInteger("currentYear", this.currentYear)
            .addInteger("priorYear", this.priorYear)
            .buildJson();
    }
}
