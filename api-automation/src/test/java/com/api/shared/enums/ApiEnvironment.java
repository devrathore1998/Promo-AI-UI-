package com.api.shared.enums;

/**
 * API Environment Enum
 */
public enum ApiEnvironment {
    UAT("uat", "https://promo-assistant-ai-uat.symphonyretailai.com/api"),
    STAGING("staging", "https://promo-assistant-ai-staging.symphonyretailai.com/api"),
    PRODUCTION("prod", "https://promo-assistant-ai.symphonyretailai.com/api");

    private String name;
    private String baseUrl;

    ApiEnvironment(String name, String baseUrl) {
        this.name = name;
        this.baseUrl = baseUrl;
    }

    public String getName() { return name; }
    public String getBaseUrl() { return baseUrl; }

    public static ApiEnvironment fromString(String env) {
        for (ApiEnvironment e : ApiEnvironment.values()) {
            if (e.name.equalsIgnoreCase(env)) {
                return e;
            }
        }
        return UAT;
    }
}
