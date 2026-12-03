package com.promoai.tests.regression;

import org.testng.annotations.*;
import io.qameta.allure.*;
import static org.testng.Assert.*;
import com.promoai.base.BaseTest;
import com.promoai.pages.DashboardPage;
import com.promoai.pages.NationalViewPage;

@Feature("Dashboard Regression Testing")
@Story("Dashboard Core Functionality")
public class DashboardRegressionTest extends BaseTest {

    private DashboardPage dashboardPage;
    private NationalViewPage nationalViewPage;

    @BeforeClass
    public void initializePage() {
        logInfo("Initializing Dashboard Test");
        dashboardPage = new DashboardPage(driver);
        nationalViewPage = new NationalViewPage(driver);
    }

    @Test(description = "Verify dashboard loads successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Dashboard should load without errors and display all key components")
    public void testDashboardLoads() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Verify dashboard is loaded");
        boolean loaded = dashboardPage.isDashboardLoaded();
        assertTrue(loaded, "Dashboard should be loaded successfully");

        logStep("3. Verify key sections are visible");
        assertTrue(dashboardPage.isCIGTableDisplayed(), "CIG table should be visible");
        assertTrue(dashboardPage.isMetricCardsDisplayed(), "Metric cards should be visible");

        logSuccess("✓ Dashboard loaded successfully with all components");
    }

    @Test(description = "Test navigation menu functionality")
    @Severity(SeverityLevel.CRITICAL)
    public void testNavigationMenu() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Verify navigation menu is visible");
        assertTrue(dashboardPage.isNavigationMenuVisible(), "Navigation menu should be visible");

        logStep("3. Verify all navigation options");
        int menuItems = dashboardPage.getNavigationMenuItemCount();
        assertTrue(menuItems >= 3, "Should have at least 3 menu items");

        logStep("4. Test clicking navigation items");
        dashboardPage.clickNavigationItem("National View");
        Thread.sleep(2000);
        boolean navigated = driver.getCurrentUrl().contains("national-view");
        assertTrue(navigated, "Should navigate to National View");

        logSuccess("✓ Navigation menu working correctly");
    }

    @Test(description = "Verify breadcrumb navigation")
    @Severity(SeverityLevel.HIGH)
    public void testBreadcrumbNavigation() throws InterruptedException {
        logStep("1. Navigate to CIG details");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(2000);
        dashboardPage.clickFirstCIG();
        Thread.sleep(2000);

        logStep("2. Verify breadcrumbs are displayed");
        assertTrue(dashboardPage.isBreadcrumbDisplayed(), "Breadcrumbs should be visible");

        logStep("3. Click on breadcrumb to go back");
        dashboardPage.clickBreadcrumb("Dashboard");
        Thread.sleep(2000);
        boolean isBack = driver.getCurrentUrl().contains("cig-dashboard");
        assertTrue(isBack, "Should navigate back to dashboard via breadcrumb");

        logSuccess("✓ Breadcrumb navigation working");
    }

    @Test(description = "Test page refresh maintains state")
    @Severity(SeverityLevel.HIGH)
    public void testPageRefresh() throws InterruptedException {
        logStep("1. Apply a filter");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        dashboardPage.applyFilter("Category", "Ice Cream");
        Thread.sleep(2000);

        logStep("2. Record filtered data");
        int rowsBeforeRefresh = dashboardPage.getCIGTableRowCount();
        logInfo("Rows before refresh: " + rowsBeforeRefresh);

        logStep("3. Refresh page");
        driver.navigate().refresh();
        Thread.sleep(3000);

        logStep("4. Verify filter is still applied");
        boolean filterStillActive = dashboardPage.isFilterActive("Category", "Ice Cream");
        assertTrue(filterStillActive, "Filter should persist after refresh");

        int rowsAfterRefresh = dashboardPage.getCIGTableRowCount();
        assertEquals(rowsBeforeRefresh, rowsAfterRefresh, "Data should be same after refresh");

        logSuccess("✓ Page state maintained after refresh");
    }

    @Test(description = "Verify back button functionality")
    @Severity(SeverityLevel.HIGH)
    public void testBackButtonNavigation() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(2000);

        logStep("2. Click on a CIG to view details");
        dashboardPage.clickFirstCIG();
        Thread.sleep(2000);
        String detailsUrl = driver.getCurrentUrl();

        logStep("3. Click browser back button");
        driver.navigate().back();
        Thread.sleep(2000);

        logStep("4. Verify we're back at dashboard");
        String currentUrl = driver.getCurrentUrl();
        assertNotEquals(currentUrl, detailsUrl, "Should navigate back");
        assertTrue(currentUrl.contains("cig-dashboard"), "Should be on dashboard");

        logSuccess("✓ Back button working correctly");
    }

    @Test(description = "Test single filter application")
    @Severity(SeverityLevel.CRITICAL)
    public void testSingleFilterApplication() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Record total rows");
        int totalRows = dashboardPage.getCIGTableRowCount();
        logInfo("Total rows: " + totalRows);

        logStep("3. Apply filter for 'Beverages'");
        dashboardPage.applyFilter("Category", "Beverages");
        Thread.sleep(2000);

        logStep("4. Verify filtered results");
        int filteredRows = dashboardPage.getCIGTableRowCount();
        logInfo("Filtered rows: " + filteredRows);
        assertTrue(filteredRows < totalRows, "Filtered results should be less than total");
        assertTrue(filteredRows > 0, "Should have at least some results");

        logStep("5. Verify all visible rows are 'Beverages'");
        boolean allCorrect = dashboardPage.verifyAllRowsMatch("Category", "Beverages");
        assertTrue(allCorrect, "All visible rows should match the filter");

        logSuccess("✓ Single filter working correctly");
    }

    @Test(description = "Test combining multiple filters")
    @Severity(SeverityLevel.CRITICAL)
    public void testMultipleFiltersCombined() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Apply first filter - Category");
        dashboardPage.applyFilter("Category", "Ice Cream");
        Thread.sleep(1500);

        logStep("3. Apply second filter - Division");
        dashboardPage.applyFilter("Division", "East");
        Thread.sleep(1500);

        logStep("4. Verify combined filters applied");
        boolean categoryFilter = dashboardPage.isFilterActive("Category", "Ice Cream");
        boolean divisionFilter = dashboardPage.isFilterActive("Division", "East");
        assertTrue(categoryFilter && divisionFilter, "Both filters should be active");

        logStep("5. Verify results match both criteria");
        int filteredRows = dashboardPage.getCIGTableRowCount();
        assertTrue(filteredRows > 0, "Should have results for combined filter");

        logSuccess("✓ Multiple filters working correctly");
    }

    @Test(description = "Test clear all filters")
    @Severity(SeverityLevel.HIGH)
    public void testFilterClearAll() throws InterruptedException {
        logStep("1. Navigate and apply multiple filters");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);
        dashboardPage.applyFilter("Category", "Ice Cream");
        Thread.sleep(1000);
        dashboardPage.applyFilter("Division", "East");
        Thread.sleep(2000);

        logStep("2. Record filtered row count");
        int filteredRows = dashboardPage.getCIGTableRowCount();

        logStep("3. Click Clear All");
        dashboardPage.clickClearAllFilters();
        Thread.sleep(2000);

        logStep("4. Verify all filters cleared");
        int clearedRows = dashboardPage.getCIGTableRowCount();
        assertTrue(clearedRows > filteredRows, "Should have more rows after clearing filters");
        assertFalse(dashboardPage.isFilterActive("Category", "Ice Cream"), "Category filter should be cleared");
        assertFalse(dashboardPage.isFilterActive("Division", "East"), "Division filter should be cleared");

        logSuccess("✓ Clear All functionality working");
    }

    @Test(description = "Test compact view number formatting")
    @Severity(SeverityLevel.HIGH)
    public void testCompactViewFormatting() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Ensure compact view is active");
        dashboardPage.switchToCompactView();
        Thread.sleep(1000);

        logStep("3. Verify number formatting");
        String revenue = dashboardPage.getMetricValue("Total Revenue");
        logInfo("Compact format: " + revenue);

        // Should be like: $1.7M, $2.3B, etc.
        assertTrue(revenue.matches("\\$[0-9]+\\.[0-9]+[KMB]"),
            "Numbers should be in compact format (e.g., $1.7M)");

        logSuccess("✓ Compact view formatting correct");
    }

    @Test(description = "Test full view number formatting")
    @Severity(SeverityLevel.HIGH)
    public void testFullViewFormatting() throws InterruptedException {
        logStep("1. Navigate to dashboard");
        driver.navigate().to(baseUrl + "/cig-dashboard");
        Thread.sleep(3000);

        logStep("2. Switch to full view");
        dashboardPage.switchToFullView();
        Thread.sleep(1000);

        logStep("3. Verify full number formatting");
        String revenue = dashboardPage.getMetricValue("Total Revenue");
        logInfo("Full format: " + revenue);

        // Should be like: $1,234,567.89
        assertTrue(revenue.matches("\\$[0-9,]+\\.[0-9]{2}"),
            "Numbers should be in full format (e.g., $1,234,567.89)");

        logSuccess("✓ Full view formatting correct");
    }
}
