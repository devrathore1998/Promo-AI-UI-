# GitHub Actions Daily Regression Test Setup Guide

## 📋 Overview

This guide explains how to set up GitHub Actions for automated daily regression testing and reporting for both API and UI test suites across UAT and PROD environments.

---

## 🔧 Prerequisites

1. **GitHub Repository** - Public or Private with Actions enabled
2. **Allure** - Command-line tool for report generation
3. **Maven** - For test execution
4. **Java 21** - Runtime environment
5. **Slack Webhook** (Optional) - For Slack notifications
6. **Email Configuration** (Optional) - For email notifications
7. **AWS S3** (Optional) - For report archival

---

## 📁 File Structure

```
.github/
└── workflows/
    └── daily-regression-tests.yml

scripts/
├── generate_daily_report.py
└── prepare_notification.py

config/
├── config-uat.properties
└── config-prod.properties
```

---

## 🔐 GitHub Secrets Setup

Navigate to: **Settings → Secrets and Variables → Actions**

### Required Secrets

#### 1. **Email Configuration**
```
EMAIL_USER          : your-email@gmail.com
EMAIL_PASSWORD      : your-app-password
```

> For Gmail, use [App Password](https://support.google.com/accounts/answer/185833)

#### 2. **Slack Integration** (Optional)
```
SLACK_WEBHOOK       : https://hooks.slack.com/services/YOUR/WEBHOOK/URL
```

> Create webhook at: https://api.slack.com/apps → Your App → Incoming Webhooks

#### 3. **AWS S3** (Optional)
```
AWS_ACCESS_KEY_ID     : your-access-key
AWS_SECRET_ACCESS_KEY : your-secret-key
```

#### 4. **GitHub Token** (Auto-generated)
```
GITHUB_TOKEN        : Already available automatically
```

---

## ⚙️ Configuration Files

### 1. Create `config/config-uat.properties`

```properties
# Base URLs
base.url=https://uat-instance.symphonyretailai.com
api.base.url=https://api-uat.symphonyretailai.com
ui.base.url=https://ui-uat.symphonyretailai.com

# Browser Configuration
browser=chrome
headless=false
maximize.window=true

# Timeout Configuration
explicit.wait=15
page.load.timeout=30
implicit.wait=0

# Test Credentials
test.username=test_user_uat
test.password=${TEST_PASSWORD_UAT}

# Environment
environment=uat
test.data.env=uat
```

### 2. Create `config/config-prod.properties`

```properties
# Base URLs
base.url=https://prod-instance.symphonyretailai.com
api.base.url=https://api-prod.symphonyretailai.com
ui.base.url=https://ui-prod.symphonyretailai.com

# Browser Configuration
browser=chrome
headless=true
maximize.window=true

# Timeout Configuration
explicit.wait=20
page.load.timeout=40
implicit.wait=0

# Test Credentials
test.username=test_user_prod
test.password=${TEST_PASSWORD_PROD}

# Environment
environment=prod
test.data.env=prod
```

---

## 🕐 Schedule Configuration

The workflow runs on a schedule defined in the YAML file:

```yaml
on:
  schedule:
    # Run daily at 6 AM UTC (11:30 AM IST)
    - cron: '0 6 * * *'
```

### Common Cron Schedules

| Time | Cron | Timezone |
|------|------|----------|
| 6:00 AM UTC (11:30 AM IST) | `0 6 * * *` | UTC |
| 7:00 PM IST (1:30 PM UTC) | `0 13 * * *` | IST |
| Midnight UTC | `0 0 * * *` | UTC |
| Every 4 hours | `0 */4 * * *` | UTC |
| Monday-Friday 9 AM UTC | `0 9 * * 1-5` | UTC |

---

## 📧 Email Configuration for Gmail

### Step 1: Enable 2-Factor Authentication
1. Go to https://myaccount.google.com/
2. Select **Security** (left sidebar)
3. Enable **2-Step Verification**

### Step 2: Create App Password
1. Go to **App passwords**
2. Select **Mail** and **Windows Computer**
3. Copy the generated 16-character password
4. Add to GitHub Secrets as `EMAIL_PASSWORD`

---

## 🔗 Slack Webhook Setup

### Step 1: Create Slack App
1. Go to https://api.slack.com/apps
2. Click **Create New App**
3. Choose **From scratch**
4. Name: `Test Reports`
5. Select your workspace

### Step 2: Enable Incoming Webhooks
1. Go to **Incoming Webhooks**
2. Toggle **Activate Incoming Webhooks** to On
3. Click **Add New Webhook to Workspace**
4. Select channel: `#test-reports`
5. Copy the webhook URL
6. Add to GitHub Secrets as `SLACK_WEBHOOK`

---

## ☁️ AWS S3 Setup (Optional)

### Step 1: Create S3 Bucket
```bash
aws s3 mb s3://test-reports-bucket --region us-east-1
```

### Step 2: Create IAM User
1. Go to AWS IAM Console
2. Create new user: `github-actions-user`
3. Attach policy:

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Action": [
        "s3:PutObject",
        "s3:GetObject",
        "s3:ListBucket"
      ],
      "Resource": [
        "arn:aws:s3:::test-reports-bucket",
        "arn:aws:s3:::test-reports-bucket/*"
      ]
    }
  ]
}
```

### Step 3: Get Access Keys
1. Create **Access Keys**
2. Add to GitHub Secrets:
   - `AWS_ACCESS_KEY_ID`
   - `AWS_SECRET_ACCESS_KEY`

---

## 🧪 Test Execution Flow

```
Scheduled Time (6 AM UTC)
    ↓
├─→ API Tests - UAT (parallel)
│   ├─ Run tests
│   ├─ Generate Allure report
│   └─ Upload artifacts
│
├─→ API Tests - PROD (parallel)
│   ├─ Run tests
│   ├─ Generate Allure report
│   └─ Upload artifacts
│
├─→ UI Tests - UAT (parallel)
│   ├─ Run tests
│   ├─ Generate Allure report
│   └─ Upload artifacts
│
└─→ UI Tests - PROD (parallel)
    ├─ Run tests
    ├─ Generate Allure report
    └─ Upload artifacts
    
    ↓
Generate Consolidated Report
    ├─ Parse all XML results
    ├─ Create HTML report
    ├─ Create Markdown summary
    └─ Create JSON data
    
    ↓
Archive Reports
    ├─ Upload to S3
    ├─ Upload GitHub artifacts
    └─ Keep for 90 days
    
    ↓
Send Notifications
    ├─ Slack message
    ├─ Email report
    └─ GitHub comment
```

---

## 📊 Report Contents

### HTML Report (`index.html`)
- Summary statistics cards
- Detailed results table
- Failed tests list
- Pass rate calculation
- Responsive design

### Markdown Summary (`SUMMARY.md`)
- Overall statistics
- Suite-by-suite breakdown
- Failed tests listing
- Status badges

### JSON Report (`report.json`)
- Machine-readable format
- All statistics
- Failed test details
- Timestamp

---

## 🚀 Manual Trigger

You can manually trigger the workflow:

1. Go to **Actions** tab
2. Select **Daily Regression Test Suite**
3. Click **Run workflow**
4. Choose environment:
   - `uat` - Run only UAT tests
   - `prod` - Run only PROD tests
   - `both` - Run all tests (default)

---

## 📈 Monitoring & Troubleshooting

### Check Workflow Status
1. Go to **Actions** tab
2. Click on the workflow run
3. View job logs

### Common Issues

#### Issue: Tests Timeout
**Solution:** Increase timeout in workflow:
```yaml
timeout-minutes: 120  # Increase from 60
```

#### Issue: Email Not Sending
**Solution:** Verify Gmail app password:
```bash
# Test SMTP connection
swaks -t your-email@gmail.com \
      -f github-actions@example.com \
      -s smtp.gmail.com:465 \
      -au your-email@gmail.com \
      -p "your-app-password"
```

#### Issue: Slack Webhook Fails
**Solution:** Verify webhook URL:
```bash
curl -X POST -H 'Content-type: application/json' \
  --data '{"text":"Test"}' \
  YOUR_WEBHOOK_URL
```

#### Issue: Allure Report Not Generated
**Solution:** Install Allure:
```bash
# Windows
choco install allure

# macOS
brew install allure

# Linux
sudo apt-get install allure
```

---

## 📱 Slack Message Format

The Slack notification includes:

```
🧪 Daily Regression Test Report

API Tests - UAT ✅ Passed: 124 | Failed: 2 | Pass Rate: 98.4%
API Tests - PROD ✅ Passed: 126 | Failed: 0 | Pass Rate: 100%
UI Tests - UAT ✅ Passed: 116 | Failed: 0 | Pass Rate: 100%
UI Tests - PROD ⚠️ Passed: 113 | Failed: 3 | Pass Rate: 97.4%

Overall Summary
📈 Total: 479/484 Passed (99.0%)
🔗 View Full Report
```

---

## 📧 Email Report Format

**Subject:** `Daily Regression Report - 2024-03-15`

**Body:** HTML formatted report with:
- Executive summary
- Results table
- Failed tests list
- Trend indicators
- Call-to-action links

---

## 🔄 Artifact Retention Policy

| Artifact | Retention |
|----------|-----------|
| Test Reports | 30 days |
| Allure Reports | 30 days |
| Consolidated Report | 90 days |
| S3 Archive | 180 days (configurable) |

---

## ✅ Verification Checklist

- [ ] Repository has Actions enabled
- [ ] All secrets configured in GitHub
- [ ] Configuration files created (config-uat.properties, config-prod.properties)
- [ ] Workflow YAML file exists (.github/workflows/daily-regression-tests.yml)
- [ ] Python scripts exist (scripts/generate_daily_report.py, scripts/prepare_notification.py)
- [ ] Email credentials verified (Gmail app password)
- [ ] Slack webhook tested
- [ ] AWS S3 bucket created (if using S3)
- [ ] First manual workflow run successful
- [ ] Notifications received (email/Slack)
- [ ] Reports generated and accessible

---

## 🎯 Next Steps

1. **Day 1-2:** Setup secrets and configuration
2. **Day 3:** Manual workflow trigger and verify
3. **Day 4:** Wait for scheduled run (6 AM UTC)
4. **Day 5:** Review reports and adjust thresholds
5. **Day 6+:** Monitor trends and optimize

---

## 📞 Support

For issues or questions:

1. Check GitHub Actions logs
2. Review workflow file syntax
3. Verify secrets are configured
4. Check test suite prerequisites
5. Review this guide's troubleshooting section

---

**Last Updated:** 2026-12-03  
**Version:** 1.0
