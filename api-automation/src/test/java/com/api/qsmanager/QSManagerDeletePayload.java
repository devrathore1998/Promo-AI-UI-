package com.api.qsmanager;

import utilities.TestDataBuilder;

public class QSManagerDeletePayload {
    private String key;

    public QSManagerDeletePayload() {
        this("KEY_001");
    }

    public QSManagerDeletePayload(String key) {
        this.key = key;
    }

    public String build() {
        return new TestDataBuilder()
            .addString("key", this.key)
            .buildJson();
    }
}
