#!/usr/bin/env python3
"""
Generate consolidated daily regression test report
Combines results from API and UI tests for UAT and PROD environments
"""

import os
import sys
import json
import xml.etree.ElementTree as ET
from datetime import datetime
from pathlib import Path
from typing import Dict, List, Tuple

class TestReportGenerator:
    def __init__(self, artifacts_path: str):
        self.artifacts_path = Path(artifacts_path)
        self.report_dir = Path("daily-report")
        self.report_dir.mkdir(exist_ok=True)

        self.results = {
            "api-uat": {"total": 0, "passed": 0, "failed": 0, "skipped": 0},
            "api-prod": {"total": 0, "passed": 0, "failed": 0, "skipped": 0},
            "ui-uat": {"total": 0, "passed": 0, "failed": 0, "skipped": 0},
            "ui-prod": {"total": 0, "passed": 0, "failed": 0, "skipped": 0},
        }

        self.failed_tests = {
            "api-uat": [],
            "api-prod": [],
            "ui-uat": [],
            "ui-prod": [],
        }

    def parse_test_results(self):
        """Parse XML test results from all test suites"""
        for suite in ["api-test-reports-uat", "api-test-reports-prod", "ui-test-reports-uat", "ui-test-reports-prod"]:
            suite_key = suite.replace("-test-reports-", "-")
            test_reports_dir = self.artifacts_path / suite / "junitreports"

            if not test_reports_dir.exists():
                print(f"⚠️  Warning: {suite_key} test reports not found")
                continue

            self._parse_test_suite(test_reports_dir, suite_key)

    def _parse_test_suite(self, test_dir: Path, suite_key: str):
        """Parse individual test XML files"""
        for xml_file in test_dir.glob("TEST-*.xml"):
            try:
                tree = ET.parse(xml_file)
                testsuite = tree.getroot()

                tests = int(testsuite.get("tests", 0))
                failures = int(testsuite.get("failures", 0))
                skipped = int(testsuite.get("skipped", 0))
                passed = tests - failures - skipped

                self.results[suite_key]["total"] += tests
                self.results[suite_key]["passed"] += passed
                self.results[suite_key]["failed"] += failures
                self.results[suite_key]["skipped"] += skipped

                # Extract failed test names
                for testcase in testsuite.findall("testcase"):
                    failure = testcase.find("failure")
                    error = testcase.find("error")

                    if failure is not None or error is not None:
                        test_name = testcase.get("name")
                        self.failed_tests[suite_key].append(test_name)

            except Exception as e:
                print(f"❌ Error parsing {xml_file}: {e}")

    def calculate_statistics(self) -> Dict:
        """Calculate overall statistics"""
        total_tests = sum(r["total"] for r in self.results.values())
        total_passed = sum(r["passed"] for r in self.results.values())
        total_failed = sum(r["failed"] for r in self.results.values())
        total_skipped = sum(r["skipped"] for r in self.results.values())

        pass_rate = (total_passed / total_tests * 100) if total_tests > 0 else 0

        return {
            "total": total_tests,
            "passed": total_passed,
            "failed": total_failed,
            "skipped": total_skipped,
            "pass_rate": pass_rate,
        }

    def generate_html_report(self):
        """Generate HTML report"""
        stats = self.calculate_statistics()
        timestamp = datetime.now().strftime("%Y-%m-%d %H:%M:%S")

        html_content = f"""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Daily Regression Report - {datetime.now().date()}</title>
    <style>
        * {{
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }}

        body {{
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }}

        .container {{
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 10px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
            overflow: hidden;
        }}

        .header {{
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }}

        .header h1 {{
            font-size: 2.5em;
            margin-bottom: 10px;
        }}

        .header p {{
            font-size: 1.1em;
            opacity: 0.9;
        }}

        .content {{
            padding: 30px;
        }}

        .summary-cards {{
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 40px;
        }}

        .card {{
            padding: 20px;
            border-radius: 8px;
            text-align: center;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }}

        .card.total {{
            background: #e8f4f8;
            border-left: 4px solid #2196F3;
        }}

        .card.passed {{
            background: #e8f5e9;
            border-left: 4px solid #4CAF50;
        }}

        .card.failed {{
            background: #ffebee;
            border-left: 4px solid #f44336;
        }}

        .card.skipped {{
            background: #fff3e0;
            border-left: 4px solid #ff9800;
        }}

        .card-number {{
            font-size: 2em;
            font-weight: bold;
            margin: 10px 0;
        }}

        .card-label {{
            font-size: 0.9em;
            color: #666;
            text-transform: uppercase;
        }}

        .results-table {{
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }}

        .results-table th {{
            background: #f5f5f5;
            padding: 12px;
            text-align: left;
            border-bottom: 2px solid #ddd;
            font-weight: 600;
        }}

        .results-table td {{
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }}

        .results-table tr:hover {{
            background: #f9f9f9;
        }}

        .status-badge {{
            display: inline-block;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 0.85em;
            font-weight: 600;
        }}

        .status-pass {{
            background: #4CAF50;
            color: white;
        }}

        .status-fail {{
            background: #f44336;
            color: white;
        }}

        .section {{
            margin-top: 40px;
            padding-top: 20px;
            border-top: 2px solid #eee;
        }}

        .section h2 {{
            color: #333;
            margin-bottom: 20px;
            font-size: 1.5em;
        }}

        .failed-tests {{
            background: #fff5f5;
            border-left: 4px solid #f44336;
            padding: 15px;
            border-radius: 4px;
            margin-top: 10px;
        }}

        .failed-tests ul {{
            margin-left: 20px;
        }}

        .failed-tests li {{
            margin: 5px 0;
            color: #d32f2f;
            font-family: 'Courier New', monospace;
        }}

        .footer {{
            background: #f5f5f5;
            padding: 20px;
            text-align: center;
            color: #666;
            font-size: 0.9em;
        }}

        .pass-rate {{
            font-size: 2em;
            font-weight: bold;
            color: {'#4CAF50' if stats['pass_rate'] >= 95 else '#ff9800' if stats['pass_rate'] >= 80 else '#f44336'};
        }}
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🧪 Daily Regression Test Report</h1>
            <p>{datetime.now().date()}</p>
        </div>

        <div class="content">
            <div class="summary-cards">
                <div class="card total">
                    <div class="card-label">Total Tests</div>
                    <div class="card-number">{stats['total']}</div>
                </div>

                <div class="card passed">
                    <div class="card-label">Passed</div>
                    <div class="card-number">{stats['passed']}</div>
                </div>

                <div class="card failed">
                    <div class="card-label">Failed</div>
                    <div class="card-number">{stats['failed']}</div>
                </div>

                <div class="card skipped">
                    <div class="card-label">Skipped</div>
                    <div class="card-number">{stats['skipped']}</div>
                </div>
            </div>

            <div style="text-align: center; margin: 30px 0;">
                <div style="font-size: 1.2em; margin-bottom: 10px;">Pass Rate</div>
                <div class="pass-rate">{stats['pass_rate']:.1f}%</div>
            </div>

            <div class="section">
                <h2>📊 Test Results by Suite & Environment</h2>

                <table class="results-table">
                    <thead>
                        <tr>
                            <th>Test Suite</th>
                            <th>Environment</th>
                            <th>Total</th>
                            <th>Passed</th>
                            <th>Failed</th>
                            <th>Skipped</th>
                            <th>Pass Rate</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
"""

        for suite_key, results in self.results.items():
            suite_name, env = suite_key.rsplit("-", 1)
            suite_display = "API Tests" if suite_name == "api" else "UI Tests"
            env_display = env.upper()

            total = results["total"]
            passed = results["passed"]
            failed = results["failed"]
            skipped = results["skipped"]
            pass_rate = (passed / total * 100) if total > 0 else 0
            status = "PASS" if failed == 0 else "FAIL"
            status_class = "status-pass" if failed == 0 else "status-fail"

            html_content += f"""
                        <tr>
                            <td>{suite_display}</td>
                            <td>{env_display}</td>
                            <td>{total}</td>
                            <td style="color: #4CAF50;"><strong>{passed}</strong></td>
                            <td style="color: #f44336;"><strong>{failed}</strong></td>
                            <td style="color: #ff9800;">{skipped}</td>
                            <td><strong>{pass_rate:.1f}%</strong></td>
                            <td><span class="status-badge {status_class}">{status}</span></td>
                        </tr>
"""

        html_content += """
                    </tbody>
                </table>
            </div>
"""

        # Add failed tests section
        all_failed = []
        for suite_key, tests in self.failed_tests.items():
            if tests:
                all_failed.append((suite_key, tests))

        if all_failed:
            html_content += """
            <div class="section">
                <h2>❌ Failed Tests</h2>
"""
            for suite_key, tests in all_failed:
                suite_name, env = suite_key.rsplit("-", 1)
                suite_display = "API Tests" if suite_name == "api" else "UI Tests"
                env_display = env.upper()

                html_content += f"""
                <div class="failed-tests">
                    <strong>{suite_display} - {env_display}</strong>
                    <ul>
"""
                for test in tests[:10]:  # Show top 10 failed tests
                    html_content += f"                        <li>{test}</li>\n"

                if len(tests) > 10:
                    html_content += f"                        <li><em>... and {len(tests) - 10} more</em></li>\n"

                html_content += """
                    </ul>
                </div>
"""
            html_content += """
            </div>
"""

        html_content += f"""
            <div class="section">
                <h2>📌 Recommendations</h2>
                <ul style="margin-left: 20px;">
"""

        if stats['pass_rate'] >= 95:
            html_content += "<li>✅ All test suites performing well - no action needed</li>\n"
        elif stats['pass_rate'] >= 80:
            html_content += "<li>⚠️ Some failures detected - review failed tests and retry</li>\n"
        else:
            html_content += "<li>🔴 Multiple failures - immediate investigation required</li>\n"

        html_content += f"""
                </ul>
            </div>
        </div>

        <div class="footer">
            <p>Generated on {timestamp}</p>
            <p>Report Archive: test-reports-bucket/regression-reports/</p>
        </div>
    </div>
</body>
</html>
"""

        report_path = self.report_dir / "index.html"
        with open(report_path, "w") as f:
            f.write(html_content)

        print(f"✅ HTML report generated: {report_path}")

    def generate_summary_markdown(self):
        """Generate markdown summary"""
        stats = self.calculate_statistics()

        md_content = f"""# Daily Regression Test Report

**Date:** {datetime.now().date()}

## 📊 Summary

| Metric | Value |
|--------|-------|
| **Total Tests** | {stats['total']} |
| **Passed** | {stats['passed']} ✅ |
| **Failed** | {stats['failed']} ❌ |
| **Skipped** | {stats['skipped']} ⏭️ |
| **Pass Rate** | {stats['pass_rate']:.1f}% |

## 📋 Detailed Results

"""

        for suite_key, results in self.results.items():
            suite_name, env = suite_key.rsplit("-", 1)
            suite_display = "API Tests" if suite_name == "api" else "UI Tests"

            total = results["total"]
            passed = results["passed"]
            failed = results["failed"]
            skipped = results["skipped"]
            pass_rate = (passed / total * 100) if total > 0 else 0
            status = "✅ PASS" if failed == 0 else "❌ FAIL"

            md_content += f"""
### {suite_display} - {env.upper()}
- Status: {status}
- Total: {total} | Passed: {passed} | Failed: {failed} | Skipped: {skipped}
- Pass Rate: **{pass_rate:.1f}%**
"""

        if any(self.failed_tests.values()):
            md_content += "\n## ❌ Failed Tests\n"
            for suite_key, tests in self.failed_tests.items():
                if tests:
                    suite_name, env = suite_key.rsplit("-", 1)
                    md_content += f"\n### {suite_name.upper()} - {env.upper()}\n"
                    for test in tests[:5]:
                        md_content += f"- {test}\n"
                    if len(tests) > 5:
                        md_content += f"- ... and {len(tests) - 5} more\n"

        summary_path = self.report_dir / "SUMMARY.md"
        with open(summary_path, "w") as f:
            f.write(md_content)

        print(f"✅ Markdown summary generated: {summary_path}")

    def generate_json_report(self):
        """Generate JSON report for programmatic access"""
        stats = self.calculate_statistics()

        json_data = {
            "timestamp": datetime.now().isoformat(),
            "statistics": stats,
            "suites": self.results,
            "failed_tests": self.failed_tests,
        }

        json_path = self.report_dir / "report.json"
        with open(json_path, "w") as f:
            json.dump(json_data, f, indent=2)

        print(f"✅ JSON report generated: {json_path}")

    def run(self):
        """Run report generation"""
        print("🚀 Starting report generation...")
        print(f"📁 Artifacts path: {self.artifacts_path}")

        self.parse_test_results()
        self.generate_html_report()
        self.generate_summary_markdown()
        self.generate_json_report()

        print("\n✅ Report generation complete!")
        print(f"📊 Reports saved to: {self.report_dir}")

if __name__ == "__main__":
    artifacts_path = sys.argv[1] if len(sys.argv) > 1 else "all-reports"
    generator = TestReportGenerator(artifacts_path)
    generator.run()
