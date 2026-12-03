package com.api.metric;

import utilities.TestDataBuilder;

public class ActivePromotionsListPayload {
    private String status;
    private String sortBy;

    public ActivePromotionsListPayload() {
        this.status = "ACTIVE";
        this.sortBy = "DATE";
    }

    public String build() {
        return new TestDataBuilder()
            .addString("status", this.status)
            .addString("sortBy", this.sortBy)
            .buildJson();
    }
}
