#!/usr/bin/env python3
"""
Prepare and format notification for Slack and Email
"""

import json
from pathlib import Path
from datetime import datetime

def load_report_data():
    """Load JSON report data"""
    report_path = Path("daily-report/report.json")

    if not report_path.exists():
        return None

    with open(report_path, 'r') as f:
        return json.load(f)

def format_number(num):
    """Format number with emoji"""
    return f"**{num}**"

def prepare_notification():
    """Prepare notification content"""
    data = load_report_data()

    if not data:
        print("❌ Report data not found")
        return

    stats = data.get("statistics", {})
    suites = data.get("suites", {})

    # Determine overall status
    if stats['pass_rate'] >= 95:
        status_emoji = "✅"
        status_text = "PASSED"
        color = "good"
    elif stats['pass_rate'] >= 80:
        status_emoji = "⚠️"
        status_text = "PARTIAL"
        color = "warning"
    else:
        status_emoji = "❌"
        status_text = "FAILED"
        color = "danger"

    # Build notification message
    notification = {
        "status": status_text,
        "emoji": status_emoji,
        "color": color,
        "stats": stats,
        "suites": suites,
        "timestamp": datetime.now().isoformat(),
    }

    # Save notification data
    with open("daily-report/notification.json", "w") as f:
        json.dump(notification, f, indent=2)

    # Print for GitHub Actions
    print(f"STATUS={status_text}")
    print(f"EMOJI={status_emoji}")
    print(f"COLOR={color}")

    # Print summary
    print(f"\n{'='*60}")
    print(f"{status_emoji} Daily Regression Test Report - {status_text}")
    print(f"{'='*60}")
    print(f"\nOverall Pass Rate: {stats['pass_rate']:.1f}%")
    print(f"Total Tests: {stats['total']}")
    print(f"Passed: {stats['passed']} | Failed: {stats['failed']} | Skipped: {stats['skipped']}")

    print(f"\n{'Suite':<20} {'Environment':<15} {'Total':<8} {'Passed':<8} {'Failed':<8} {'Pass %':<10}")
    print("-" * 70)

    for suite_key, results in suites.items():
        suite_name, env = suite_key.rsplit("-", 1)
        suite_display = "API" if suite_name == "api" else "UI"

        total = results["total"]
        passed = results["passed"]
        failed = results["failed"]
        pass_rate = (passed / total * 100) if total > 0 else 0

        print(f"{suite_display:<20} {env.upper():<15} {total:<8} {passed:<8} {failed:<8} {pass_rate:<10.1f}%")

    print(f"\nReport generated: {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}")

if __name__ == "__main__":
    prepare_notification()
