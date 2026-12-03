package com.api.nationalwisecigs;

import utilities.TestDataBuilder;

public class Top10CigsPerDivisionPayload {
    private String division;
    private String sortBy;

    public Top10CigsPerDivisionPayload() {
        this("ALL");
    }

    public Top10CigsPerDivisionPayload(String division) {
        this.division = division;
        this.sortBy = "SALES";
    }

    public String build() {
        return new TestDataBuilder()
            .addString("division", this.division)
            .addString("sortBy", this.sortBy)
            .buildJson();
    }
}
