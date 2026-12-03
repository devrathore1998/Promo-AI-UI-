package com.api.promo;

import utilities.TestDataBuilder;

public class PromoStoreClusterDetailsPayload {
    private int eventId;
    private String clusterType;

    public PromoStoreClusterDetailsPayload() {
        this(1);
    }

    public PromoStoreClusterDetailsPayload(int eventId) {
        this.eventId = eventId;
        this.clusterType = "STANDARD";
    }

    public String build() {
        return new TestDataBuilder()
            .addInteger("eventId", this.eventId)
            .addString("clusterType", this.clusterType)
            .buildJson();
    }
}
