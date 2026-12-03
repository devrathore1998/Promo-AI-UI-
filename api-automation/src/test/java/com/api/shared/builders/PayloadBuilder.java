package com.api.shared.builders;

import com.google.gson.JsonObject;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Generic Payload Builder - Can be used for any JSON payload
 */
public class PayloadBuilder {

    private JsonObject payload;
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public PayloadBuilder() {
        this.payload = new JsonObject();
    }

    public PayloadBuilder add(String key, String value) {
        payload.addProperty(key, value);
        return this;
    }

    public PayloadBuilder add(String key, int value) {
        payload.addProperty(key, value);
        return this;
    }

    public PayloadBuilder add(String key, boolean value) {
        payload.addProperty(key, value);
        return this;
    }

    public PayloadBuilder add(String key, double value) {
        payload.addProperty(key, value);
        return this;
    }

    public String build() {
        return gson.toJson(payload);
    }
}
