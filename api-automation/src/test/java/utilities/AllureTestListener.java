package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Allure;

/**
 * Allure Test Listener for generating detailed test reports
 * Supplements the built-in AllureTestLifecycle with custom attachments and logging
 * Enhanced with comprehensive error handling and metrics
 */
public class AllureTestListener implements ITestListener {

    private static final Logger logger = LoggerFactory.getLogger(AllureTestListener.class);
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * Invoked before the test suite starts
     */
    @Override
    public void onStart(ITestContext context) {
        String suiteName = context.getName();
        logger.info("========================================");
        logger.info("Test Suite Started: {}", suiteName);
        logger.info("Start Time: {}", dateFormat.format(new Date()));
        logger.info("========================================");

        Allure.feature("Test Suite: " + suiteName);
        Allure.story("API Automation Test Suite");
        Allure.step("Test suite initialization - " + suiteName);
    }

    /**
     * Invoked before each test method starts
     */
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getTestClass().getName() + "." + result.getMethod().getMethodName();
        String displayName = result.getMethod().getMethodName();

        logger.info("----------------------------------------");
        logger.info("Test Started: {}", testName);
        logger.info("Start Time: {}", dateFormat.format(new Date(result.getStartMillis())));
        logger.info("----------------------------------------");

        Allure.feature("Test: " + displayName);
        Allure.step("Starting test: " + testName);
    }

    /**
     * Invoked when a test method completes successfully
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        long duration = result.getEndMillis() - result.getStartMillis();

        logger.info("✓ Test PASSED: {}", testName);
        logger.info("  Duration: {} ms", duration);

        Allure.addAttachment(
            "Test Result",
            "text/plain",
            "✓ Test passed successfully\nDuration: " + duration + " ms"
        );

        Allure.step("✓ Test completed successfully (Duration: " + duration + "ms)");
    }

    /**
     * Invoked when a test method fails
     */
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        long duration = result.getEndMillis() - result.getStartMillis();

        Throwable throwable = result.getThrowable();
        String errorMessage = throwable != null ? throwable.getMessage() : "Unknown error";
        String stackTrace = throwable != null ? getStackTrace(throwable) : "No stack trace available";

        logger.error("✗ Test FAILED: {}", testName);
        logger.error("  Duration: {} ms", duration);
        logger.error("  Error: {}", errorMessage);
        logger.error("  Stack Trace:\n{}", stackTrace);

        Allure.addAttachment(
            "Error Details",
            "text/plain",
            "✗ Test failed\nError: " + errorMessage + "\nDuration: " + duration + " ms"
        );

        Allure.addAttachment(
            "Stack Trace",
            "text/plain",
            stackTrace
        );

        Allure.step("✗ Test failed with error: " + errorMessage);
    }

    /**
     * Invoked when a test method is skipped
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        logger.info("⊗ Test SKIPPED: {}", testName);

        Allure.addAttachment(
            "Skip Reason",
            "text/plain",
            "Test was skipped"
        );

        Allure.step("⊗ Test skipped");
    }

    /**
     * Invoked when a test method fails but is within success percentage
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.warn("Test {} failed but within success percentage", testName);

        Allure.step("Test failed but within success percentage");
    }

    /**
     * Invoked after all test methods have run and before the suite ends
     */
    @Override
    public void onFinish(ITestContext context) {
        String suiteName = context.getName();
        int totalTests = context.getAllTestMethods().length;
        int passedTests = context.getPassedTests().size();
        int failedTests = context.getFailedTests().size();
        int skippedTests = context.getSkippedTests().size();
        long duration = context.getEndDate().getTime() - context.getStartDate().getTime();

        logger.info("========================================");
        logger.info("Test Suite Completed: {}", suiteName);
        logger.info("Total Tests: {}", totalTests);
        logger.info("✓ Passed: {}", passedTests);
        logger.info("✗ Failed: {}", failedTests);
        logger.info("⊗ Skipped: {}", skippedTests);
        logger.info("Duration: {} ms", duration);
        logger.info("========================================");

        String summary = String.format("Test Suite Summary\n" +
                "Total: %d\nPassed: %d\nFailed: %d\nSkipped: %d\nDuration: %d ms",
                totalTests, passedTests, failedTests, skippedTests, duration);

        Allure.addAttachment("Test Summary", "text/plain", summary);
        Allure.step("Test suite completed - " + summary);
    }

    /**
     * Helper method to extract stack trace as string
     */
    private String getStackTrace(Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        sb.append(throwable.toString()).append("\n");

        for (StackTraceElement element : throwable.getStackTrace()) {
            sb.append("\tat ").append(element).append("\n");
        }

        if (throwable.getCause() != null) {
            sb.append("Caused by: ").append(getStackTrace(throwable.getCause()));
        }

        return sb.toString();
    }
}
