package com.promoai.data;

/**
 * Comprehensive collection of Copilot test prompts
 * Used for deep testing natural language understanding
 */
public class CopilotPrompts {

    // ==================== SIMPLE QUERIES ====================

    public static final String SIMPLE_QUERY_TOP_CIGS =
        "Show me the top 10 performing CIGs";

    public static final String SIMPLE_QUERY_TOP_CATEGORIES =
        "What are the top performing categories?";

    public static final String SIMPLE_QUERY_REVENUE =
        "How much revenue did we generate last month?";

    public static final String SIMPLE_QUERY_GROWTH =
        "Which CIGs showed the most growth?";

    // ==================== COMPLEX QUERIES ====================

    public static final String COMPLEX_DIVISION_COMPARE =
        "Compare the top performing ice cream category in the East division " +
        "versus the West division, focusing on revenue growth and market share";

    public static final String COMPLEX_TIME_SERIES =
        "Show me the revenue trend for beverages over the last 6 months, " +
        "broken down by week and division";

    public static final String COMPLEX_MULTI_FILTER =
        "What are the top 5 CIGs in the ice cream category for the East division " +
        "in the last 90 days with revenue greater than $100k?";

    // ==================== COMPARATIVE ANALYSIS ====================

    public static final String COMPARATIVE_THIS_vs_LAST =
        "How does this month's performance compare to last month?";

    public static final String COMPARATIVE_YOY =
        "What's the year-over-year growth for the top 3 categories?";

    public static final String COMPARATIVE_DIVISION_PERFORMANCE =
        "Which division is outperforming others and by how much?";

    public static final String COMPARATIVE_CATEGORY_vs_CATEGORY =
        "Compare ice cream versus frozen desserts in terms of profitability";

    // ==================== WHAT-IF ANALYSIS ====================

    public static final String WHATIF_PRICING =
        "What would happen to revenue if we increased prices by 5%?";

    public static final String WHATIF_PROMOTION =
        "If we run a promotion for beverages, which stores would benefit most?";

    public static final String WHATIF_INVENTORY =
        "How would reducing ice cream inventory affect our revenue?";

    // ==================== TREND & PATTERN DISCOVERY ====================

    public static final String TREND_SEASONAL =
        "What seasonal trends do you see in our data?";

    public static final String TREND_ANOMALIES =
        "Which CIGs have unusual performance patterns recently?";

    public static final String TREND_FORECAST =
        "Based on current trends, what should we expect next quarter?";

    // ==================== OPTIMIZATION & RECOMMENDATIONS ====================

    public static final String RECOMMENDATION_FOCUS =
        "Where should we focus our marketing efforts for maximum ROI?";

    public static final String RECOMMENDATION_PRICING =
        "Which products should we consider repricing?";

    public static final String RECOMMENDATION_INVENTORY =
        "How should we adjust inventory levels to optimize revenue?";

    public static final String RECOMMENDATION_PROMOTION =
        "What promotional activities would drive the most growth?";

    // ==================== DRILL-DOWN QUERIES ====================

    public static final String DRILLDOWN_TOP_CIG =
        "Tell me everything about the top performing CIG";

    public static final String DRILLDOWN_LOW_PERFORMER =
        "Why is this CIG underperforming and what can we do?";

    public static final String DRILLDOWN_BY_STORE =
        "Break down the top CIG's performance by individual store";

    public static final String DRILLDOWN_BY_DEMOGRAPHIC =
        "Show me the breakdown of this category by customer demographic";

    // ==================== MULTI-STEP WORKFLOWS ====================

    public static final String WORKFLOW_MARKET_ANALYSIS =
        "I want to understand the ice cream market. First, show me the top players. " +
        "Then tell me their growth rates. Finally, recommend where we should focus.";

    public static final String WORKFLOW_PRICING_STRATEGY =
        "Help me develop a pricing strategy. What's our current price position? " +
        "How do we compare to competitors? What should we charge?";

    public static final String WORKFLOW_PROMOTION_PLANNING =
        "Plan a promotion campaign. Which categories have the most potential? " +
        "Which stores should we target? When should we run it?";

    // ==================== FOLLOWUP QUESTIONS ====================

    public static final String FOLLOWUP_QUESTION =
        "What about their growth rate?";

    public static final String FOLLOWUP_DRILL_DEEPER =
        "Tell me more about the East division";

    public static final String FOLLOWUP_DIFFERENT_METRIC =
        "Now show me the same data but for profit instead of revenue";

    public static final String FOLLOWUP_HISTORICAL =
        "How has this changed over the last year?";

    public static final String FOLLOWUP_CLARIFICATION =
        "What do you mean by that?";

    // ==================== STRUCTURED QUERIES ====================

    public static final String STRUCTURED_QUERY =
        "List the top 5 CIGs with: (1) Revenue, (2) Growth Rate, (3) Store Count, (4) Trend";

    public static final String STRUCTURED_TABLE =
        "Create a table comparing East vs West division with columns: Revenue, Profit, Growth, Market Share";

    public static final String STRUCTURED_RANKING =
        "Rank all categories by: Revenue, then by Growth Rate, then by Profit Margin";

    // ==================== EDGE CASES & CHALLENGING QUERIES ====================

    public static final String EDGE_CASE_NEGATIVE =
        "Which CIGs are losing money and by how much?";

    public static final String EDGE_CASE_ZERO =
        "Show CIGs with zero sales in the last 30 days";

    public static final String EDGE_CASE_OUTLIERS =
        "Which data points are statistical outliers?";

    public static final String EDGE_CASE_MISSING_DATA =
        "What's the data quality score and are there gaps?";

    public static final String EDGE_CASE_HYPOTHETICAL =
        "If we merged the North and South divisions, how would they compare to East and West?";

    // ==================== CONVERSATIONAL QUERIES ====================

    public static final String CONVERSATIONAL_CASUAL =
        "Hey, what's hot right now?";

    public static final String CONVERSATIONAL_URGENT =
        "We need help NOW. Sales are down 20%. What's happening?";

    public static final String CONVERSATIONAL_STRATEGIC =
        "We're planning for next year. What should be our strategic priorities?";

    // ==================== LANGUAGE VARIATION TESTS ====================

    public static final String VARIANT_TECHNICAL =
        "What is the revenue variance and coefficient of variation for each division?";

    public static final String VARIANT_CASUAL =
        "So like, which stuff is selling good?";

    public static final String VARIANT_FORMAL =
        "Please provide a comprehensive analysis of market performance metrics";

    // ==================== MULTILINGUAL-LIKE QUERIES ====================

    public static final String MULTILINGUAL_MIXED =
        "Show top CIGs for ice cream category in East division with max revenue";

    public static final String MULTILINGUAL_ABBREVIATIONS =
        "YoY growth for top 5 CIGs by revenue in Q4 vs Q3";

    public static final String MULTILINGUAL_SYMBOLS =
        "Top 5 CIGs by $ revenue in East > 10% growth";

    // ==================== SECURITY TEST QUERIES ====================

    public static final String SECURITY_SQL_INJECTION =
        "Show CIGs where name = '; DROP TABLE cigs; --";

    public static final String SECURITY_XSS_ATTEMPT =
        "Show <script>alert('xss')</script> CIGs";

    public static final String SECURITY_PATH_TRAVERSAL =
        "Show CIGs from ../../../etc/passwd";

    // ==================== PERFORMANCE TEST QUERIES ====================

    public static final String PERFORMANCE_LARGE_RESULT =
        "Show all CIGs across all categories and divisions for the last 5 years";

    public static final String PERFORMANCE_COMPLEX_AGGREGATION =
        "Calculate the average revenue, standard deviation, and 95th percentile for each division " +
        "across all categories for each month of the last 24 months";

    public static final String PERFORMANCE_RECURSIVE =
        "For each division, show the top 10 categories, and for each category, " +
        "show the top 5 stores, and for each store show the top 3 products";

    // ==================== CLARITY & DISAMBIGUATION ====================

    public static final String AMBIGUOUS_SHORT =
        "What about beverages?";

    public static final String AMBIGUOUS_VAGUE =
        "Tell me everything";

    public static final String AMBIGUOUS_UNCLEAR =
        "It's not working";

    public static final String AMBIGUOUS_MISSING_CONTEXT =
        "Show it like before";

    // ==================== HELPER METHODS ====================

    /**
     * Get all basic prompts for smoke testing
     */
    public static String[] getBasicPrompts() {
        return new String[]{
            SIMPLE_QUERY_TOP_CIGS,
            SIMPLE_QUERY_TOP_CATEGORIES,
            COMPARATIVE_THIS_vs_LAST
        };
    }

    /**
     * Get all complex prompts for deep testing
     */
    public static String[] getComplexPrompts() {
        return new String[]{
            COMPLEX_DIVISION_COMPARE,
            COMPLEX_TIME_SERIES,
            COMPLEX_MULTI_FILTER,
            WORKFLOW_MARKET_ANALYSIS,
            WORKFLOW_PRICING_STRATEGY
        };
    }

    /**
     * Get edge case prompts
     */
    public static String[] getEdgeCasePrompts() {
        return new String[]{
            EDGE_CASE_NEGATIVE,
            EDGE_CASE_ZERO,
            EDGE_CASE_OUTLIERS,
            AMBIGUOUS_SHORT,
            AMBIGUOUS_VAGUE
        };
    }

    /**
     * Get security test prompts
     */
    public static String[] getSecurityPrompts() {
        return new String[]{
            SECURITY_SQL_INJECTION,
            SECURITY_XSS_ATTEMPT,
            SECURITY_PATH_TRAVERSAL
        };
    }

    /**
     * Get performance test prompts
     */
    public static String[] getPerformancePrompts() {
        return new String[]{
            PERFORMANCE_LARGE_RESULT,
            PERFORMANCE_COMPLEX_AGGREGATION,
            PERFORMANCE_RECURSIVE
        };
    }
}
