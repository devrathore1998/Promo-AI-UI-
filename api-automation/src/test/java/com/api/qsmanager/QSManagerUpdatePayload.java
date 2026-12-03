package com.api.qsmanager;

import utilities.TestDataBuilder;

public class QSManagerUpdatePayload {
    private String key;
    private String value;

    public QSManagerUpdatePayload() {
        this("KEY_001", "VALUE_001");
    }

    public QSManagerUpdatePayload(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("key", this.key)
            .addString("value", this.value)
            .buildJson();
    }
}
