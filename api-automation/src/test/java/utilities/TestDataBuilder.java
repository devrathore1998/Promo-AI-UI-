package utilities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

/**
 * TestDataBuilder - Builder pattern for creating test payloads
 * Provides fluent API for building JSON payloads for API tests
 */
public class TestDataBuilder {

    private static final Logger logger = LoggerFactory.getLogger(TestDataBuilder.class);
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private JsonObject payload;

    public TestDataBuilder() {
        this.payload = new JsonObject();
        logger.debug("TestDataBuilder initialized");
    }

    /**
     * Add string value to payload
     */
    public TestDataBuilder addString(String key, String value) {
        logger.debug("Adding string property - Key: {}, Value: {}", key, value);
        payload.addProperty(key, value);
        return this;
    }

    /**
     * Add integer value to payload
     */
    public TestDataBuilder addInteger(String key, int value) {
        logger.debug("Adding integer property - Key: {}, Value: {}", key, value);
        payload.addProperty(key, value);
        return this;
    }

    /**
     * Add long value to payload
     */
    public TestDataBuilder addLong(String key, long value) {
        logger.debug("Adding long property - Key: {}, Value: {}", key, value);
        payload.addProperty(key, value);
        return this;
    }

    /**
     * Add double value to payload
     */
    public TestDataBuilder addDouble(String key, double value) {
        logger.debug("Adding double property - Key: {}, Value: {}", key, value);
        payload.addProperty(key, value);
        return this;
    }

    /**
     * Add boolean value to payload
     */
    public TestDataBuilder addBoolean(String key, boolean value) {
        logger.debug("Adding boolean property - Key: {}, Value: {}", key, value);
        payload.addProperty(key, value);
        return this;
    }

    /**
     * Add nested object to payload
     */
    public TestDataBuilder addObject(String key, TestDataBuilder builder) {
        logger.debug("Adding nested object - Key: {}", key);
        payload.add(key, builder.build());
        return this;
    }

    /**
     * Add nested JsonObject to payload
     */
    public TestDataBuilder addObject(String key, JsonObject object) {
        logger.debug("Adding JsonObject - Key: {}", key);
        payload.add(key, object);
        return this;
    }

    /**
     * Add array of strings to payload
     */
    public TestDataBuilder addStringArray(String key, String... values) {
        logger.debug("Adding string array - Key: {}, Size: {}", key, values.length);
        com.google.gson.JsonArray array = new com.google.gson.JsonArray();
        for (String value : values) {
            array.add(value);
        }
        payload.add(key, array);
        return this;
    }

    /**
     * Add array of integers to payload
     */
    public TestDataBuilder addIntegerArray(String key, int... values) {
        logger.debug("Adding integer array - Key: {}, Size: {}", key, values.length);
        com.google.gson.JsonArray array = new com.google.gson.JsonArray();
        for (int value : values) {
            array.add(value);
        }
        payload.add(key, array);
        return this;
    }

    /**
     * Clear payload
     */
    public TestDataBuilder clear() {
        logger.debug("Clearing payload");
        this.payload = new JsonObject();
        return this;
    }

    /**
     * Get payload as JsonObject
     */
    public JsonObject build() {
        logger.debug("Building payload");
        return payload;
    }

    /**
     * Get payload as JSON string (formatted)
     */
    public String buildJson() {
        String json = gson.toJson(payload);
        logger.debug("Built JSON payload:\n{}", json);
        return json;
    }

    /**
     * Get payload as JSON string (compact)
     */
    public String buildCompactJson() {
        String json = new com.google.gson.Gson().toJson(payload);
        logger.debug("Built compact JSON payload: {}", json);
        return json;
    }

    /**
     * Builder for F5 Core Bundle request
     */
    public static TestDataBuilder createF5CoreBundlePayload(String runId) {
        return new TestDataBuilder()
            .addObject("run_context",
                new TestDataBuilder().addString("run_id", runId));
    }

    /**
     * Builder for F2 Intake request
     */
    public static TestDataBuilder createF2IntakePayload(int eventId, int departmentId, int geographyId, int weekId) {
        return new TestDataBuilder()
            .addInteger("event_id", eventId)
            .addInteger("department_id", departmentId)
            .addInteger("geography_id", geographyId)
            .addInteger("week_id", weekId)
            .addObject("scope_data",
                new TestDataBuilder().addString("status", "ACTIVE"));
    }

    /**
     * Builder for generic request with run context
     */
    public static TestDataBuilder createPayloadWithRunContext(String runId) {
        return new TestDataBuilder()
            .addObject("run_context",
                new TestDataBuilder().addString("run_id", runId));
    }

    /**
     * Builder for request with event context
     */
    public static TestDataBuilder createPayloadWithEventContext(int eventId, String status) {
        return new TestDataBuilder()
            .addInteger("event_id", eventId)
            .addString("status", status);
    }

    /**
     * Print payload for debugging
     */
    public TestDataBuilder print() {
        logger.info("Payload:\n{}", buildJson());
        return this;
    }
}
