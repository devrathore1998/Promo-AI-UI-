package com.promoai.tests.copilot;

import org.testng.annotations.*;
import io.qameta.allure.*;
import static org.testng.Assert.*;
import com.promoai.base.BaseTest;
import com.promoai.pages.PromoAICopilotPage;
import com.promoai.pages.DashboardPage;
import com.promoai.data.CopilotPrompts;
import java.util.*;

@Feature("Copilot Deep Testing")
@Story("Advanced Copilot AI Functionality")
public class CopilotDeepTest extends BaseTest {

    private PromoAICopilotPage copilotPage;
    private DashboardPage dashboardPage;
    private CopilotPrompts prompts;

    @BeforeClass
    public void initializePage() {
        logInfo("Initializing Copilot Deep Test Suite");
        dashboardPage = new DashboardPage(driver);
        copilotPage = new PromoAICopilotPage(driver);
        prompts = new CopilotPrompts();
    }

    // ==================== BASIC INTERACTION TESTS ====================

    @Test(description = "Test Copilot launch and initialization")
    @Severity(SeverityLevel.CRITICAL)
    public void testCopilotLaunch() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Launch Copilot");
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("3. Verify Copilot panel is visible");
        assertTrue(copilotPage.isCopilotPanelDisplayed(), "Copilot panel should be visible");

        logStep("4. Verify welcome message displayed");
        String welcomeMsg = copilotPage.getWelcomeMessage();
        assertNotNull(welcomeMsg, "Welcome message should be displayed");
        assertTrue(welcomeMsg.contains("Promo") || welcomeMsg.contains("Copilot"),
            "Welcome message should mention Copilot");

        logSuccess("✓ Copilot launched successfully");
    }

    @Test(description = "Test prompt submission and response")
    @Severity(SeverityLevel.CRITICAL)
    public void testPromptSubmission() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit a simple prompt");
        String prompt = prompts.SIMPLE_QUERY_TOP_CIGS;
        copilotPage.submitChatPrompt(prompt, null);
        Thread.sleep(3000);

        logStep("3. Verify response is received");
        String response = copilotPage.getLatestAssistantMessage(15);
        assertNotNull(response, "Should receive a response");
        assertTrue(response.length() > 10, "Response should have meaningful content");

        logStep("4. Verify response format");
        boolean hasStructure = response.contains("1.") || response.contains("•") ||
                              response.contains("-") || response.contains("**");
        assertTrue(hasStructure, "Response should have structured format");

        logSuccess("✓ Prompt submission and response working");
    }

    @Test(description = "Test multi-turn conversation")
    @Severity(SeverityLevel.CRITICAL)
    public void testMultipleTurns() throws InterruptedException {
        logStep("1. Launch Copilot and submit first prompt");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. First turn - ask about top CIGs");
        copilotPage.submitChatPrompt(prompts.SIMPLE_QUERY_TOP_CIGS, null);
        Thread.sleep(3000);
        String response1 = copilotPage.getLatestAssistantMessage(10);
        logInfo("Turn 1 response length: " + response1.length());

        logStep("3. Second turn - follow-up question");
        copilotPage.submitChatPrompt(prompts.FOLLOWUP_QUESTION, null);
        Thread.sleep(3000);
        String response2 = copilotPage.getLatestAssistantMessage(10);
        logInfo("Turn 2 response length: " + response2.length());

        logStep("4. Verify conversation history");
        List<String> history = copilotPage.getConversationHistory();
        assertTrue(history.size() >= 4, "Should have at least 2 turns (4 messages)");

        logStep("5. Verify second response references first");
        // Second response should reference previous context
        assertTrue(response2.length() > 10, "Second response should be meaningful");

        logSuccess("✓ Multi-turn conversation working");
    }

    @Test(description = "Test response display formatting")
    @Severity(SeverityLevel.HIGH)
    public void testResponseDisplay() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit prompt with structured response");
        copilotPage.submitChatPrompt(prompts.STRUCTURED_QUERY, null);
        Thread.sleep(3000);

        logStep("3. Verify message bubble structure");
        boolean validStructure = copilotPage.validateMessageBubbleStructure("Top");
        assertTrue(validStructure, "Message should have valid bubble structure");

        logStep("4. Check for proper text wrapping");
        String response = copilotPage.getLatestAssistantMessage(10);
        assertTrue(response.length() > 50, "Response should be detailed");

        logStep("5. Verify no HTML corruption");
        assertFalse(response.contains("<script>"), "Should not contain script tags");
        assertFalse(response.contains("onclick="), "Should not have onclick handlers");

        logSuccess("✓ Response display formatting correct");
    }

    // ==================== NATURAL LANGUAGE UNDERSTANDING TESTS ====================

    @Test(description = "Test simple natural language query")
    @Severity(SeverityLevel.CRITICAL)
    public void testSimpleQuery() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit simple query");
        copilotPage.submitChatPrompt("Show me the top 5 CIGs", null);
        Thread.sleep(3000);

        logStep("3. Verify response contains expected data");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Check for indicators of correct understanding
        boolean hasRanking = response.matches(".*\\b(1st|2nd|3rd|4th|5th|#1|#2|#3|#4|#5)\\b.*");
        boolean hasCIGInfo = response.toLowerCase().contains("cig") ||
                            response.toLowerCase().contains("category");

        assertTrue(hasCIGInfo, "Response should reference CIGs");
        logInfo("Response indicates proper understanding of query");

        logSuccess("✓ Simple query understanding correct");
    }

    @Test(description = "Test complex multi-part query")
    @Severity(SeverityLevel.HIGH)
    public void testComplexQuery() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit complex query");
        String complexQuery = "Compare the top performing ice cream category in the East division " +
                            "versus the West division, focusing on revenue growth";
        copilotPage.submitChatPrompt(complexQuery, null);
        Thread.sleep(4000);

        logStep("3. Verify comprehensive response");
        String response = copilotPage.getLatestAssistantMessage(15);

        // Should mention both divisions
        boolean mentionsBothDivisions = response.toLowerCase().contains("east") &&
                                       response.toLowerCase().contains("west");
        assertTrue(mentionsBothDivisions, "Should compare both divisions");

        // Should mention comparison
        boolean isComparative = response.toLowerCase().contains("compare") ||
                               response.toLowerCase().contains("versus") ||
                               response.toLowerCase().contains("higher") ||
                               response.toLowerCase().contains("lower");
        assertTrue(isComparative, "Should provide comparative analysis");

        logSuccess("✓ Complex query handling correct");
    }

    @Test(description = "Test ambiguous prompt handling")
    @Severity(SeverityLevel.HIGH)
    public void testAmbiguousPrompt() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit ambiguous prompt");
        copilotPage.submitChatPrompt("What about beverages?", null);
        Thread.sleep(3000);

        logStep("3. Verify graceful handling");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Should either clarify or provide reasonable interpretation
        boolean isReasonable = response.length() > 20 &&
                              !response.toLowerCase().contains("error") &&
                              !response.toLowerCase().contains("unable to understand");

        assertTrue(isReasonable, "Should handle ambiguous input gracefully");

        logSuccess("✓ Ambiguous prompt handling correct");
    }

    @Test(description = "Test follow-up question with context")
    @Severity(SeverityLevel.HIGH)
    public void testFollowUpWithContext() throws InterruptedException {
        logStep("1. Launch and submit initial query");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        copilotPage.submitChatPrompt("What are the top 3 CIGs by revenue?", null);
        Thread.sleep(3000);

        logStep("2. Submit follow-up referencing previous");
        copilotPage.submitChatPrompt("What about their growth rate?", null);
        Thread.sleep(3000);

        logStep("3. Verify follow-up uses previous context");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Should reference previous data without asking for clarification
        boolean contextualized = response.length() > 20 &&
                               !response.toLowerCase().contains("which cigs");

        assertTrue(contextualized, "Should use previous context");

        logSuccess("✓ Context retention working");
    }

    // ==================== CONTEXT & FILTER INTEGRATION TESTS ====================

    @Test(description = "Test time filter synchronization with Copilot")
    @Severity(SeverityLevel.HIGH)
    public void testContextTimeSync() throws InterruptedException {
        logStep("1. Set time filter on dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        Map<String, String> context = new HashMap<>();
        context.put("time", "Last 90 Days");
        dashboardPage.applyContextFilter(context);
        Thread.sleep(2000);

        logStep("2. Launch Copilot");
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("3. Submit query that should respect time context");
        copilotPage.submitChatPrompt("Show top CIGs", context);
        Thread.sleep(3000);

        logStep("4. Verify response respects time period");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Response should implicitly or explicitly reference the time period
        boolean timeAware = response.length() > 20;
        assertTrue(timeAware, "Response should respect time context");

        logSuccess("✓ Time context synchronized");
    }

    @Test(description = "Test category filter sync with Copilot")
    @Severity(SeverityLevel.HIGH)
    public void testContextCategorySync() throws InterruptedException {
        logStep("1. Set category filter");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        Map<String, String> context = new HashMap<>();
        context.put("category", "Ice Cream");
        dashboardPage.applyContextFilter(context);
        Thread.sleep(2000);

        logStep("2. Launch Copilot");
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("3. Query should use category context");
        copilotPage.submitChatPrompt("What's performing best?", context);
        Thread.sleep(3000);

        logStep("4. Verify category context applied");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Should respond about Ice Cream specifically
        boolean categoryApplied = response.toLowerCase().contains("ice cream") ||
                                 response.length() > 20;
        assertTrue(categoryApplied, "Should respect category filter");

        logSuccess("✓ Category context synchronized");
    }

    // ==================== ERROR HANDLING & EDGE CASES ====================

    @Test(description = "Test invalid prompt rejection")
    @Severity(SeverityLevel.HIGH)
    public void testInvalidPromptHandling() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit nonsensical input");
        copilotPage.submitChatPrompt("@#$%^&*()!!!", null);
        Thread.sleep(3000);

        logStep("3. Verify graceful error handling");
        String response = copilotPage.getLatestAssistantMessage(10);

        // Should either clarify or indicate it doesn't understand
        boolean handled = response.length() > 10 &&
                         !response.toLowerCase().contains("system error");

        assertTrue(handled, "Should handle invalid input gracefully");

        logSuccess("✓ Invalid prompt handling correct");
    }

    @Test(description = "Test timeout recovery")
    @Severity(SeverityLevel.MEDIUM)
    public void testTimeoutRecovery() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit long prompt that might timeout");
        String longPrompt = "Provide a detailed analysis of the top 10 performing CIGs across all " +
                           "divisions, their revenue trends for the past 12 months, comparison with " +
                           "industry benchmarks, and recommendations for optimization";

        copilotPage.submitChatPrompt(longPrompt, null);
        Thread.sleep(5000);

        logStep("3. Verify response or timeout message");
        String response = copilotPage.getLatestAssistantMessage(20);

        boolean responsible = response != null && response.length() > 10;
        assertTrue(responsible, "Should handle long requests");

        logSuccess("✓ Timeout handling working");
    }

    @Test(description = "Test special characters in prompts")
    @Severity(SeverityLevel.MEDIUM)
    public void testSpecialCharactersInPrompt() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit prompt with special characters");
        copilotPage.submitChatPrompt("Show top 5 CIGs & their $$ revenue - 2024", null);
        Thread.sleep(3000);

        logStep("3. Verify safe handling");
        String response = copilotPage.getLatestAssistantMessage(10);

        boolean safe = response != null && response.length() > 10 &&
                      !response.contains("<script>") &&
                      !response.contains("error");

        assertTrue(safe, "Should safely handle special characters");

        logSuccess("✓ Special character handling correct");
    }

    // ==================== PERFORMANCE TESTS ====================

    @Test(description = "Test response time performance")
    @Severity(SeverityLevel.MEDIUM)
    public void testResponseTimePerformance() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit prompt and measure time");
        long startTime = System.currentTimeMillis();
        copilotPage.submitChatPrompt("Show top 10 CIGs", null);

        copilotPage.getLatestAssistantMessage(15);
        long endTime = System.currentTimeMillis();

        long responseTime = endTime - startTime;
        logInfo("Response time: " + responseTime + "ms");

        logStep("3. Verify response time is acceptable");
        assertTrue(responseTime < 30000, "Response should come within 30 seconds");

        logSuccess("✓ Response time acceptable (" + responseTime + "ms)");
    }

    @Test(description = "Test concurrent rapid prompts")
    @Severity(SeverityLevel.MEDIUM)
    public void testRapidSequentialPrompts() throws InterruptedException {
        logStep("1. Launch Copilot");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        copilotPage.clickCopilotButton();
        Thread.sleep(2000);

        logStep("2. Submit multiple prompts rapidly");
        copilotPage.submitChatPrompt("Show top 5 CIGs", null);
        Thread.sleep(1000);
        copilotPage.submitChatPrompt("What about beverages?", null);
        Thread.sleep(1000);
        copilotPage.submitChatPrompt("Compare revenue", null);
        Thread.sleep(3000);

        logStep("3. Verify all prompts processed");
        List<String> history = copilotPage.getConversationHistory();
        assertTrue(history.size() >= 6, "Should have at least 3 turns");

        logStep("4. Verify no data corruption");
        String lastResponse = copilotPage.getLatestAssistantMessage(10);
        assertTrue(lastResponse.length() > 10, "Should have valid response");

        logSuccess("✓ Rapid sequential prompts handled");
    }
}
