package utilities;

/**
 * Utility class for storing API configuration and credentials
 * Supports multiple environments and comprehensive API configuration
 */
public class APIConstants {

    // ==================== ENVIRONMENT CONFIGURATION ====================
    private static final String ENV = System.getenv("APP_ENV") != null ?
        System.getenv("APP_ENV") : "uat"; // Default to UAT

    // Base URI - Environment-aware
    public static final String BASE_URI = getBaseUri();

    // ==================== AUTHENTICATION CREDENTIALS ====================
    // Basic Authentication
    public static final String USERNAME = "promo_diag_svc";
    public static final String PASSWORD = "pD!9xK#mRq2@Lv7nZw$4eY";

    // Token (if needed for Bearer token authentication)
    public static final String TOKEN = "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9";

    // ==================== API ENDPOINTS - F5 APIs ====================
    public static final String FILTERS_ENDPOINT = "/filters/get_filters";
    public static final String F5_PULL0_ENDPOINT = "/f5/pull0";
    public static final String F5_PREPULL1_ENDPOINT = "/f5/pre-pull-1";
    public static final String F5_RUN_PULL_ENDPOINT = "/f5/pulls";
    public static final String F5_CORE_ENDPOINT = "/f5/core";
    public static final String F5_RUN_ENDPOINT = "/f5/run";
    public static final String F5_PROVENANCE_ENDPOINT = "/f5/provenance";
    public static final String F5_RESOLVE_LADDERS_ENDPOINT = "/f5/resolve/ladders";
    public static final String F5_RESOLVE_STORE_ENDPOINT = "/f5/resolve/store";
    public static final String F5_RESOLVE_PRODUCT_ENDPOINT = "/f5/resolve/product";
    public static final String F5_RESOLVE_PRODUCT_FILTER_LADDER_ENDPOINT = "/f5/resolve/product/filter-ladder";

    // ==================== API ENDPOINTS - F2 APIs ====================
    public static final String F2_RESOLVE_PAYLOAD_ENDPOINT = "/f2/resolve/payload";
    public static final String F2_RESOLVE_LADDERS_ENDPOINT = "/f2/resolve/ladders";
    public static final String F2_RESOLVE_DEPARTMENTS_ENDPOINT = "/f2/resolve/departments";
    public static final String F2_RESOLVE_DEPARTMENT_ENDPOINT = "/f2/resolve/department";
    public static final String F2_RESOLVE_GEOGRAPHY_ENDPOINT = "/f2/resolve/geography";
    public static final String F2_RESOLVE_SEARCH_EVENT_ENDPOINT = "/f2/resolve/search-event";
    public static final String F2_RESOLVE_WEEK_ENDPOINT = "/f2/resolve/week";
    public static final String F2_INTAKE_ENDPOINT = "/f2/intake";
    public static final String F2_SCOPE_RUN_ENDPOINT = "/f2/scope/run";
    public static final String F2_SCOPE_GATE_A_ENDPOINT = "/f2/scope/gate-a";
    public static final String F2_SCOPE_GATE_A_CONFIRM_ENDPOINT = "/f2/scope/gate-a/confirm";
    public static final String F2_SCOPE_STEP_ENDPOINT = "/f2/scope";
    public static final String F2_MEASUREMENT_ENDPOINT = "/f2/m";
    public static final String F2_CORE_ENDPOINT = "/f2/core";
    public static final String F2_RUN_ENDPOINT = "/f2/run";
    public static final String F2_GATE_B_ENDPOINT = "/f2/gate-b";
    public static final String F2_GATE_C_ENDPOINT = "/f2/gate-c";
    public static final String F2_ASSEMBLE_ENDPOINT = "/f2/assemble";

    // ==================== API ENDPOINTS - COPILOT APIs ====================
    public static final String COPILOT_GET_CIG_DETAILS_ENDPOINT = "/copilot/get_cig_details";
    public static final String COPILOT_GET_MECHANICS_DETAILS_ENDPOINT = "/copilot/get_mechanics_details";
    public static final String COPILOT_GET_MECHANICS_WITH_HHD_DETAILS_ENDPOINT = "/copilot/get_mechanics_with_hhd_details";
    public static final String COPILOT_GET_FOUNDATION_ENDPOINT = "/copilot/get_foundation";
    public static final String COPILOT_GET_CATEGORY_FINANCIAL_SUMMARY_ENDPOINT = "/copilot/get_category_financial_summary";
    public static final String COPILOT_GET_BASE_VELOCITY_SHELF_PRICE_ENDPOINT = "/copilot/get_base_velocity_shelf_price";
    public static final String COPILOT_GET_PRE_POST_PANTRY_ENDPOINT = "/copilot/get_pre_post_pantry";
    public static final String COPILOT_GET_PROMO_CADENCE_ENDPOINT = "/copilot/get_promo_cadence";
    public static final String COPILOT_GET_CROSS_DIVISION_YOY_ENDPOINT = "/copilot/get_cross_division_yoy";
    public static final String COPILOT_GET_VELOCITY_RECOVERY_ENDPOINT = "/copilot/get_velocity_recovery";

    // ==================== HTTP STATUS CODES ====================
    public static final int HTTP_OK = 200;
    public static final int HTTP_CREATED = 201;
    public static final int HTTP_ACCEPTED = 202;
    public static final int HTTP_BAD_REQUEST = 400;
    public static final int HTTP_UNAUTHORIZED = 401;
    public static final int HTTP_FORBIDDEN = 403;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_CONFLICT = 409;
    public static final int HTTP_UNPROCESSABLE_ENTITY = 422;
    public static final int HTTP_INTERNAL_SERVER_ERROR = 500;
    public static final int HTTP_BAD_GATEWAY = 502;
    public static final int HTTP_SERVICE_UNAVAILABLE = 503;

    // ==================== CONTENT TYPES ====================
    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String CONTENT_TYPE_XML = "application/xml";
    public static final String CONTENT_TYPE_FORM = "application/x-www-form-urlencoded";
    public static final String CONTENT_TYPE_MULTIPART = "multipart/form-data";

    // ==================== DEFAULT VALUES ====================
    public static final int DEFAULT_PULL_NUMBER = 1;
    public static final String DEFAULT_RUN_ID = "test_run_001";
    public static final int DEFAULT_TIMEOUT_SECONDS = 30;
    public static final int DEFAULT_MAX_RETRIES = 3;

    // ==================== TEST DATA DEFAULTS ====================
    public static final int DEFAULT_EVENT_ID = 1;
    public static final int DEFAULT_DEPARTMENT_ID = 333;
    public static final int DEFAULT_GEOGRAPHY_ID = 5;
    public static final int DEFAULT_WEEK_ID = 1;
    public static final String DEFAULT_STATUS = "ACTIVE";

    // ==================== LOGGING & REPORTING ====================
    public static final boolean ENABLE_REQUEST_LOGGING = true;
    public static final boolean ENABLE_RESPONSE_LOGGING = true;
    public static final boolean ENABLE_RESPONSE_BODY_LOGGING = true;

    /**
     * Get base URI based on environment
     */
    private static String getBaseUri() {
        return switch (ENV.toLowerCase()) {
            case "prod" -> "https://promo-assistant-ai.symphonyretailai.com/api";
            case "staging" -> "https://promo-assistant-ai-staging.symphonyretailai.com/api";
            default -> "https://promo-assistant-ai-uat.symphonyretailai.com/api";
        };
    }

    /**
     * Get current environment
     */
    public static String getEnvironment() {
        return ENV;
    }

    /**
     * Private constructor to prevent instantiation
     */
    private APIConstants() {
        throw new AssertionError("Cannot instantiate APIConstants");
    }
}
