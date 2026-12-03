package com.api.qsmanager;

import utilities.TestDataBuilder;

public class QSManagerAddPayload {
    private String key;
    private String value;
    private String description;

    public QSManagerAddPayload() {
        this("KEY_001", "VALUE_001");
    }

    public QSManagerAddPayload(String key, String value) {
        this.key = key;
        this.value = value;
        this.description = "";
    }

    public QSManagerAddPayload withDescription(String description) {
        this.description = description;
        return this;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("key", this.key)
            .addString("value", this.value)
            .addString("description", this.description)
            .buildJson();
    }
}
