# Regression & Copilot Test Suite - Execution Guide

**Version:** 1.0  
**Date:** 2026-11-24  
**Framework:** Selenium 4.15 + TestNG  
**Total Test Cases:** 53

---

## 📦 Project Setup

### 1. Add Dependencies to `pom.xml`

```xml
<!-- Add these to your existing pom.xml -->

<properties>
    <selenium.version>4.15.0</selenium.version>
    <testng.version>7.8.1</testng.version>
    <allure.version>2.25.0</allure.version>
    <maven.surefire.version>3.1.2</maven.surefire.version>
</properties>

<dependencies>
    <!-- Existing dependencies -->
    
    <!-- Add if not present -->
    <dependency>
        <groupId>io.qameta.allure</groupId>
        <artifactId>allure-testng</artifactId>
        <version>${allure.version}</version>
    </dependency>
    
    <dependency>
        <groupId>io.qameta.allure</groupId>
        <artifactId>allure-core</artifactId>
        <version>${allure.version}</version>
    </dependency>
</dependencies>

<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-surefire-plugin</artifactId>
            <version>${maven.surefire.version}</version>
            <configuration>
                <suiteXmlFiles>
                    <suiteXmlFile>src/test/resources/testng-regression.xml</suiteXmlFile>
                    <suiteXmlFile>src/test/resources/testng-copilot.xml</suiteXmlFile>
                </suiteXmlFiles>
                <parallel>methods</parallel>
                <threadCount>4</threadCount>
                <argLine>-Duser.timezone=UTC</argLine>
            </configuration>
        </plugin>
        
        <plugin>
            <groupId>io.qameta.allure</groupId>
            <artifactId>allure-maven</artifactId>
            <version>2.11.2</version>
        </plugin>
    </plugins>
</build>
```

### 2. Create `testng-regression.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "http://testng.org/testng-current.dtd">
<suite name="Regression Test Suite" parallel="methods" thread-count="4" verbose="2">
    
    <listeners>
        <listener class-name="io.qameta.allure.testng.AllureTestNg"/>
        <listener class-name="com.promoai.listeners.TestListener"/>
    </listeners>
    
    <test name="Dashboard Regression Tests">
        <classes>
            <class name="com.promoai.tests.regression.DashboardRegressionTest"/>
        </classes>
    </test>
    
    <test name="Data Display Regression Tests">
        <classes>
            <class name="com.promoai.tests.regression.DataDisplayRegressionTest"/>
        </classes>
    </test>
    
    <test name="National View Regression Tests">
        <classes>
            <class name="com.promoai.tests.regression.NationalViewRegressionTest"/>
        </classes>
    </test>
    
    <test name="Export Regression Tests">
        <classes>
            <class name="com.promoai.tests.regression.ExportRegressionTest"/>
        </classes>
    </test>
    
</suite>
```

### 3. Create `testng-copilot.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "http://testng.org/testng-current.dtd">
<suite name="Copilot Deep Test Suite" parallel="methods" thread-count="2" verbose="2">
    
    <listeners>
        <listener class-name="io.qameta.allure.testng.AllureTestNg"/>
        <listener class-name="com.promoai.listeners.TestListener"/>
    </listeners>
    
    <test name="Copilot Basic Tests">
        <classes>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testCopilotLaunch"/>
                    <include name="testPromptSubmission"/>
                    <include name="testMultipleTurns"/>
                    <include name="testResponseDisplay"/>
                </methods>
            </class>
        </classes>
    </test>
    
    <test name="Copilot NLU Tests">
        <classes>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testSimpleQuery"/>
                    <include name="testComplexQuery"/>
                    <include name="testAmbiguousPrompt"/>
                    <include name="testFollowUpWithContext"/>
                </methods>
            </class>
        </classes>
    </test>
    
    <test name="Copilot Context Tests">
        <classes>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testContextTimeSync"/>
                    <include name="testContextCategorySync"/>
                </methods>
            </class>
        </classes>
    </test>
    
    <test name="Copilot Error Handling Tests">
        <classes>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testInvalidPromptHandling"/>
                    <include name="testTimeoutRecovery"/>
                    <include name="testSpecialCharactersInPrompt"/>
                </methods>
            </class>
        </classes>
    </test>
    
    <test name="Copilot Performance Tests">
        <classes>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testResponseTimePerformance"/>
                    <include name="testRapidSequentialPrompts"/>
                </methods>
            </class>
        </classes>
    </test>
    
    <test name="Copilot Integration Tests">
        <classes>
            <class name="com.promoai.tests.integration.CopilotIntegrationTest"/>
        </classes>
    </test>
    
</suite>
```

---

## 🚀 Test Execution Commands

### Quick Smoke Test (10 minutes)
```bash
# Run only critical tests
mvn test -Dtest=DashboardRegressionTest#testDashboardLoads,\
CopilotDeepTest#testCopilotLaunch,\
CopilotDeepTest#testPromptSubmission
```

### UI Regression Only (45 minutes)
```bash
# Run all dashboard and UI regression tests
mvn test -Dtest=Dashboard*Test,DataDisplay*Test,NationalView*Test,Export*Test
```

### Copilot Deep Testing Only (40 minutes)
```bash
# Run all Copilot-focused tests
mvn test -Dtest=CopilotDeepTest,CopilotIntegrationTest
```

### Full Suite (90 minutes)
```bash
# Run everything - all regression + all Copilot tests
mvn clean test
```

### By Specific Category

**Regression Suite Only:**
```bash
mvn test -Dgroups=regression
```

**Copilot Basic Tests:**
```bash
mvn test -Dtest=CopilotDeepTest#testCopilotLaunch,\
CopilotDeepTest#testPromptSubmission,\
CopilotDeepTest#testMultipleTurns
```

**Integration Tests Only:**
```bash
mvn test -Dtest=CopilotIntegrationTest
```

**Performance Tests Only:**
```bash
mvn test -Dtest=CopilotDeepTest#testResponseTimePerformance,\
CopilotDeepTest#testRapidSequentialPrompts,\
CopilotIntegrationTest#testCopilotLargeDatasetPerformance
```

**Security Tests Only:**
```bash
mvn test -Dtest=CopilotDeepTest#testSpecialCharactersInPrompt,\
CopilotIntegrationTest#testCopilotSQLInjectionProtection,\
CopilotIntegrationTest#testCopilotXSSProtection
```

---

## 📊 Generating Test Reports

### Generate Allure Report
```bash
# After tests complete
mvn allure:report
# Open report
allure open target/site/allure-report
```

### View HTML Report
```bash
# Simple HTML report
target/surefire-reports/index.html
```

### Generate PDF Report
```bash
# If configured
mvn clean test allure:aggregate allure:report
# Then convert to PDF if needed
```

---

## 🔄 Continuous Integration Integration

### GitHub Actions Workflow

```yaml
name: Regression and Copilot Testing

on:
  push:
    branches: [develop, main]
  pull_request:
    branches: [develop, main]
  schedule:
    - cron: '0 2 * * *'  # Daily at 2 AM UTC

jobs:
  regression-tests:
    runs-on: windows-latest
    
    steps:
      - uses: actions/checkout@v3
      
      - name: Set up Java
        uses: actions/setup-java@v3
        with:
          java-version: '21'
          distribution: 'temurin'
      
      - name: Run Regression Tests
        run: mvn clean test -Dtest=*RegressionTest
      
      - name: Upload Regression Reports
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: regression-reports
          path: target/surefire-reports/

  copilot-tests:
    runs-on: windows-latest
    needs: regression-tests
    
    steps:
      - uses: actions/checkout@v3
      
      - name: Set up Java
        uses: actions/setup-java@v3
        with:
          java-version: '21'
          distribution: 'temurin'
      
      - name: Run Copilot Deep Tests
        run: mvn clean test -Dtest=*CopilotDeepTest,*IntegrationTest
      
      - name: Upload Copilot Reports
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: copilot-reports
          path: target/surefire-reports/

  report:
    runs-on: ubuntu-latest
    needs: [regression-tests, copilot-tests]
    if: always()
    
    steps:
      - name: Download all reports
        uses: actions/download-artifact@v3
      
      - name: Publish test results
        uses: EnricoMi/publish-unit-test-result-action/composite@v2
        if: always()
        with:
          files: '**/surefire-reports/TEST-*.xml'
```

---

## ⚙️ Configuration Files

### `config.properties`

```properties
# Base URL Configuration
base.url=https://promo-assistant-ai-uat.symphonyretailai.com

# Browser Configuration
browser=chrome
headless=false
maximize.window=true

# Timeout Configuration
explicit.wait=15
page.load.timeout=30
implicit.wait=0

# Polling Configuration
polling.interval=500
polling.timeout=20000

# Logging
log.level=INFO
screenshot.on.failure=true
video.recording=true

# Test Data
test.data.timeout=10
retry.failed.tests=2

# Allure Reporting
allure.report.path=target/allure-results
```

### `testng-custom.xml` (For Custom Runs)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "http://testng.org/testng-current.dtd">
<suite name="Custom Test Run" parallel="methods" thread-count="2">
    
    <parameter name="baseUrl" value="https://promo-assistant-ai-uat.symphonyretailai.com"/>
    
    <test name="Smoke Tests">
        <classes>
            <class name="com.promoai.tests.regression.DashboardRegressionTest">
                <methods>
                    <include name="testDashboardLoads"/>
                    <include name="testNavigationMenu"/>
                </methods>
            </class>
            <class name="com.promoai.tests.copilot.CopilotDeepTest">
                <methods>
                    <include name="testCopilotLaunch"/>
                    <include name="testSimpleQuery"/>
                </methods>
            </class>
        </classes>
    </test>
    
</suite>
```

---

## 📈 Expected Results & Pass Rates

| Test Suite | Total | Expected Pass | Expected Skip | Expected Fail |
|------------|-------|---------------|---------------|---------------|
| Dashboard Regression | 10 | 95% | 0% | 5% |
| Data Display | 8 | 95% | 0% | 5% |
| National View | 4 | 90% | 0% | 10% |
| Export | 3 | 90% | 0% | 10% |
| **Regression Total** | **25** | **93%** | **0%** | **7%** |
| Copilot Basic | 4 | 85% | 0% | 15% |
| Copilot NLU | 4 | 85% | 5% | 10% |
| Copilot Context | 2 | 90% | 0% | 10% |
| Copilot Error | 3 | 90% | 0% | 10% |
| Copilot Performance | 2 | 95% | 0% | 5% |
| Integration | 8 | 90% | 0% | 10% |
| **Copilot Total** | **28** | **88%** | **1%** | **11%** |
| **GRAND TOTAL** | **53** | **90%** | **0.5%** | **9.5%** |

---

## 🛠️ Troubleshooting

### Test Timeouts
```bash
# Increase timeout
mvn test -Dtest.timeout=120000
```

### Specific Test Failure
```bash
# Run with verbose logging
mvn test -Dtest=YourTestClass#testMethodName -X
```

### Browser Issues
```bash
# Run headless
mvn test -Dheadless=true
```

### Clear Cache
```bash
mvn clean test
```

---

## 📞 Support & Contact

For issues or questions:
1. Check the test logs: `target/surefire-reports/`
2. Review Allure reports: `target/site/allure-report/`
3. Check browser console for JS errors
4. Review screenshots in failure logs

---

**Last Updated:** 2026-11-24  
**Next Review:** 2026-12-01
