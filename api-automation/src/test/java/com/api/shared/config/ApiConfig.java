package com.api.shared.config;

/**
 * API Configuration - Central place for all API settings
 */
public class ApiConfig {

    // Environment URLs
    public static final String BASE_URL_UAT = "https://promo-assistant-ai-uat.symphonyretailai.com/api";
    public static final String BASE_URL_STAGING = "https://promo-assistant-ai-staging.symphonyretailai.com/api";
    public static final String BASE_URL_PROD = "https://promo-assistant-ai.symphonyretailai.com/api";

    // Default credentials
    public static final String DEFAULT_USERNAME = "promo_diag_svc";
    public static final String DEFAULT_PASSWORD = "pD!9xK#mRq2@Lv7nZw$4eY";

    // Default test data
    public static final int DEFAULT_EVENT_ID = 1;
    public static final int DEFAULT_DEPARTMENT_ID = 1;
    public static final int DEFAULT_GEOGRAPHY_ID = 1;
    public static final int DEFAULT_WEEK_ID = 1;

    // HTTP Status codes
    public static final int HTTP_OK = 200;
    public static final int HTTP_CREATED = 201;
    public static final int HTTP_BAD_REQUEST = 400;
    public static final int HTTP_UNAUTHORIZED = 401;
    public static final int HTTP_FORBIDDEN = 403;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_UNPROCESSABLE_ENTITY = 422;
    public static final int HTTP_SERVER_ERROR = 500;

    // Timeouts (in milliseconds)
    public static final long REQUEST_TIMEOUT = 30000;
    public static final long CONNECTION_TIMEOUT = 10000;

    // Get current base URL based on environment
    public static String getBaseUrl() {
        String env = System.getProperty("api.env", "uat").toLowerCase();
        switch(env) {
            case "staging": return BASE_URL_STAGING;
            case "prod": return BASE_URL_PROD;
            default: return BASE_URL_UAT;
        }
    }
}
