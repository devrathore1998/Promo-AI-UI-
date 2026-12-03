package com.api.qsmanager;

import utilities.TestDataBuilder;

public class QSManagerGetPayload {
    private String key;

    public QSManagerGetPayload() {
        this("KEY_001");
    }

    public QSManagerGetPayload(String key) {
        this.key = key;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("key", this.key)
            .buildJson();
    }
}
