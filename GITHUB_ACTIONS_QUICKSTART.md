# ⚡ GitHub Actions Scheduled Testing - Quick Start

Get automated daily regression tests running in **15 minutes**!

---

## 🎯 What You'll Get

✅ Automated daily test execution (API + UI, UAT + PROD)  
✅ Consolidated HTML reports  
✅ Slack/Email notifications  
✅ S3 report archival  
✅ Full audit trail  

---

## 📋 5-Minute Checklist

### Step 1: Add Workflow File (2 min)
```bash
# Already created at:
.github/workflows/daily-regression-tests.yml

# Commit to your repository:
git add .github/workflows/daily-regression-tests.yml
git commit -m "Add GitHub Actions daily regression test workflow"
git push
```

### Step 2: Add Python Scripts (1 min)
```bash
# Already created at:
scripts/generate_daily_report.py
scripts/prepare_notification.py

# Commit:
git add scripts/
git commit -m "Add test report generation scripts"
git push
```

### Step 3: Configure Secrets (5 min)

Go to: **GitHub → Settings → Secrets and Variables → Actions**

Add these secrets:

```
EMAIL_USER        = your-email@gmail.com
EMAIL_PASSWORD    = your-app-password (from Gmail)
SLACK_WEBHOOK     = https://hooks.slack.com/services/... (optional)
AWS_ACCESS_KEY    = (optional)
AWS_SECRET_KEY    = (optional)
```

### Step 4: Create Config Files (5 min)

**File: `config/config-uat.properties`**
```properties
base.url=https://uat-instance.symphonyretailai.com
api.base.url=https://api-uat.symphonyretailai.com
ui.base.url=https://ui-uat.symphonyretailai.com
browser=chrome
explicit.wait=15
test.username=test_user_uat
test.password=${TEST_PASSWORD_UAT}
environment=uat
```

**File: `config/config-prod.properties`**
```properties
base.url=https://prod-instance.symphonyretailai.com
api.base.url=https://api-prod.symphonyretailai.com
ui.base.url=https://ui-prod.symphonyretailai.com
browser=chrome
headless=true
explicit.wait=20
test.username=test_user_prod
test.password=${TEST_PASSWORD_PROD}
environment=prod
```

---

## 🚀 Test Your Setup (10 min)

### Step 1: Trigger Workflow Manually
1. Go to **GitHub → Actions**
2. Select **Daily Regression Test Suite**
3. Click **Run workflow**
4. Choose environment: `both`
5. Click **Run workflow**

### Step 2: Monitor Execution
1. Click on the running workflow
2. Watch job progress
3. Check for any failures

### Step 3: Verify Reports
1. Go to **Actions → Run Details**
2. Scroll to **Artifacts**
3. Download reports:
   - `daily-consolidated-report` - Full HTML report
   - `api-allure-report-*` - API test details
   - `ui-allure-report-*` - UI test details

---

## 📅 Automatic Scheduling

The workflow automatically runs **daily at 6 AM UTC** (11:30 AM IST).

To change the schedule, edit `.github/workflows/daily-regression-tests.yml`:

```yaml
on:
  schedule:
    - cron: '0 6 * * *'  # Change this line
```

**Common times:**
- `0 6 * * *` = 6 AM UTC (11:30 AM IST)
- `0 20 * * *` = 8 PM UTC (1:30 AM IST)
- `0 9 * * 1-5` = 9 AM UTC, Mon-Fri only

---

## 📊 Understanding Reports

### HTML Report
- 📈 Summary cards (Total, Passed, Failed, Skipped)
- 📋 Detailed results table by suite
- ❌ Failed tests list
- 📊 Pass rate percentage

### Slack Notification
```
🧪 Daily Regression Test Report
API Tests - UAT: ✅ Passed 124 | ❌ Failed 2
API Tests - PROD: ✅ Passed 126 | ❌ Failed 0
UI Tests - UAT: ✅ Passed 116 | ❌ Failed 0
UI Tests - PROD: ✅ Passed 113 | ❌ Failed 3

📈 Overall: 479/484 (99.0%)
```

### Email Report
- Formatted HTML table
- Suite-by-suite breakdown
- Failed tests with error details
- Link to full report

---

## ✅ Verification Steps

After setup, verify everything works:

```bash
# 1. Check workflow file syntax
gh workflow view daily-regression-tests.yml

# 2. List recent runs
gh run list --workflow=daily-regression-tests.yml

# 3. View latest run
gh run view <run-id> --log

# 4. Download artifacts
gh run download <run-id>
```

---

## 🔧 Troubleshooting

### "Workflow not found"
```
✓ Ensure file is at: .github/workflows/daily-regression-tests.yml
✓ Commit and push the file
✓ Wait 1-2 minutes for GitHub to recognize it
```

### "Secrets not found"
```
✓ Go to Settings → Secrets and Variables → Actions
✓ Add all required secrets
✓ Check secret names match YAML file exactly
```

### "Email not sending"
```
✓ Verify EMAIL_PASSWORD is app password, not Gmail password
✓ Enable "Less secure app access" (if needed)
✓ Test SMTP connection manually
```

### "Tests timing out"
```
✓ Increase timeout-minutes in workflow YAML
✓ Check test environment is accessible
✓ Verify network connectivity
```

### "Allure report not generated"
```
✓ Install allure-commandline
✓ Check test results XML files exist
✓ Verify allure binary is in PATH
```

---

## 📈 Scaling Up

### Add More Test Suites
Edit `.github/workflows/daily-regression-tests.yml` and add new job:

```yaml
  my-new-tests-uat:
    name: My New Tests - UAT
    runs-on: windows-latest
    steps:
      - name: Run My Tests
        run: mvn clean test -Denv=uat
```

### Add More Environments
Copy UAT/PROD jobs and modify `Denv=` parameter:

```yaml
  tests-staging:
    name: Tests - Staging
    runs-on: windows-latest
    steps:
      - name: Run Tests
        run: mvn clean test -Denv=staging
```

### Add Custom Notifications
Edit notification steps in `notify-results` job:

```yaml
  - name: Send Teams Notification
    run: |
      curl -X POST ${{ secrets.TEAMS_WEBHOOK }} \
        -H 'Content-Type: application/json' \
        -d @notification.json
```

---

## 💡 Tips & Tricks

### 1. Run Specific Test Suite
```yaml
run: mvn clean test -Dtest=*ApiTest
```

### 2. Skip Slow Tests
```yaml
run: mvn clean test -DskipSlowTests=true
```

### 3. Run Only Failed Tests
```yaml
run: mvn test -Dtest=failsafe
```

### 4. Parallel Execution
```yaml
run: mvn clean test -T 1C
```

### 5. Generate Coverage Report
```yaml
run: mvn clean test jacoco:report
```

---

## 📞 Support Resources

| Issue | Resource |
|-------|----------|
| Workflow syntax | https://docs.github.com/en/actions/using-workflows |
| Secrets | https://docs.github.com/en/actions/security-for-github-actions/security-guides/encrypted-secrets |
| Cron syntax | https://crontab.guru/ |
| Gmail app password | https://support.google.com/accounts/answer/185833 |
| Slack webhooks | https://api.slack.com/apps |
| AWS IAM | https://aws.amazon.com/iam/ |

---

## 🎓 Learning Path

**Day 1:** Setup secrets and config files  
**Day 2:** Create workflow and test scripts  
**Day 3:** Manual workflow trigger and verify  
**Day 4:** Wait for first scheduled run (6 AM UTC)  
**Day 5:** Review reports, adjust thresholds  
**Day 6+:** Monitor trends and optimize  

---

## ✨ Success Indicators

✅ Workflow appears in **Actions** tab  
✅ Manual workflow run completes successfully  
✅ Reports are generated and downloadable  
✅ Notifications received (email/Slack)  
✅ Scheduled run triggers automatically  
✅ Reports appear in S3 bucket (if configured)  

---

## 📊 Sample Output

```
Daily Regression Test Report
=============================

Date: 2024-03-15

Summary
-------
Total Tests:    484
Passed:         479 ✅
Failed:         5 ❌
Skipped:        0
Pass Rate:      99.0%

API Tests - UAT
  Total: 126 | Passed: 124 | Failed: 2 | Pass: 98.4%

API Tests - PROD
  Total: 126 | Passed: 126 | Failed: 0 | Pass: 100%

UI Tests - UAT
  Total: 116 | Passed: 116 | Failed: 0 | Pass: 100%

UI Tests - PROD
  Total: 116 | Passed: 113 | Failed: 3 | Pass: 97.4%

Failed Tests
  API-UAT: testXYZ (Known issue)
  UI-PROD: testABC, testDEF, testGHI (Flaky tests)

Generated: 2024-03-15 06:30:45 UTC
Archive: s3://test-reports-bucket/regression-reports/2024-03-15/
```

---

## 🚀 You're Ready!

**Everything is set up. Here's what happens next:**

1. **Daily:** Workflow runs automatically at 6 AM UTC
2. **On demand:** Manually trigger anytime from Actions tab
3. **Reports:** Generated and sent via Slack/Email
4. **Archive:** All reports stored in S3 for 180 days
5. **Trends:** Track test quality over time

---

**Questions?** Refer to `GITHUB_ACTIONS_SETUP.md` for detailed configuration guide.

**Let's go!** 🚀
