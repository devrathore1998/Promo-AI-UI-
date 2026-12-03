package com.api.cigs;

/**
 * CIGs Dashboard API Endpoints
 */
public class CigsEndpoints {
    public static final String BASE_PATH = "/cigs_dashboard";

    public static final String GET_CIG_PROMO_TABLE_DETAILS_HIGH_VELOCITY = BASE_PATH + "/get_cig_promo_table_details_high_velocity";
    public static final String GET_CIG_PROMO_TABLE_DETAILS = BASE_PATH + "/get_cig_promo_table_details";
    public static final String GET_BAR_CHART = BASE_PATH + "/get_bar_chart";
    public static final String GET_LINE_CHART = BASE_PATH + "/get_line_chart";
    public static final String GET_CIG_PAGE_TOP_CARDS_KPI = BASE_PATH + "/get_cig_page_top_cards_kpi";
    public static final String GET_CIG_PAGE_CIG_TACTIC_WISE_DETAILS = BASE_PATH + "/get_cig_page_cig_tactic_wise_details";
    public static final String GET_CIG_PAGE_CIG_TACTIC_WISE_WITH_HHD = BASE_PATH + "/get_cig_page_cig_tactic_wise_with_hhd_and_trips_details";
    public static final String EXPORT_CIG_PAGE_CIG_TACTIC_WISE_DETAILS = BASE_PATH + "/export_cig_page_cig_tactic_wise_details";
    public static final String EXPORT_CIG_PAGE_CIG_TACTIC_WISE_WITH_HHD = BASE_PATH + "/export_cig_page_cig_tactic_wise_with_hhd_and_trips_details";
    public static final String GET_VARIANCE_DATA = BASE_PATH + "/get_variance_data";
}
