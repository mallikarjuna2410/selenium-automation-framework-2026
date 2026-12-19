# Selenium Automation Framework

A Java-based Selenium test automation framework designed to perform end-to-end testing of the SauceDemo e-commerce application.

Built using Selenium WebDriver, Java, TestNG, and Maven, this framework follows the Page Object Model (POM) design pattern and supports both **local browser execution and Docker-based remote browser automation using Selenium Grid**.

It also includes automated test reporting, failure screenshots, and continuous integration using GitHub Actions.

## Project Overview

This project automates real-world e-commerce workflows, including authentication, product browsing, shopping cart operations, and checkout.

The framework demonstrates practical implementation of:

- Selenium WebDriver automation
- Page Object Model architecture
- Remote browser execution using Docker Selenium Grid
- Automated test execution with TestNG
- HTML reporting with ExtentReports
- Failure screenshot capture
- CI automation using GitHub Actions

## Features

- Valid and invalid login testing
- Product listing and price verification
- Add-to-cart functionality
- Remove-from-cart functionality
- End-to-end checkout testing
- Page Object Model (POM) architecture
- TestNG assertions and execution
- ExtentReports HTML reporting
- Automatic screenshots on test failures
- Local Chrome browser execution
- Docker-based Selenium Grid execution
- RemoteWebDriver integration
- GitHub Actions CI pipeline
- Headless Chrome execution in CI environments

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver 4.27.0 | Browser automation |
| TestNG 7.10.2 | Test framework |
| Maven | Build and dependency management |
| ExtentReports 5.1.2 | HTML test reporting |
| Docker | Containerization |
| Selenium Grid 4.55.0 | Remote browser execution |
| Chrome | Browser automation |
| Git & GitHub | Version control |
| GitHub Actions | Continuous Integration |

## Project Architecture

```text
selenium-automation-framework/
│
├── .github/
│   └── workflows/
│       └── selenium-tests.yml
│
├── src/
│   └── test/
│       └── java/
│           ├── base/
│           │   └── BaseTest.java
│           │
│           ├── pages/
│           │   ├── LoginPage.java
│           │   ├── ProductsPage.java
│           │   ├── CartPage.java
│           │   └── CheckoutPage.java
│           │
│           ├── tests/
│           │   ├── LoginTest.java
│           │   ├── ProductCartTest.java
│           │   └── CheckoutTest.java
│           │
│           └── utilities/
│               ├── ExtentManager.java
│               └── TestListener.java
│
├── reports/
├── screenshots/
├── docker-compose.yml
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

## Automated Test Scenarios

| Test Scenario | Description |
|---|---|
| Valid Login | Verify login with valid credentials |
| Invalid Login | Verify rejection of invalid credentials |
| Product Display | Verify product names and prices |
| Add to Cart | Verify products can be added |
| Remove from Cart | Verify products can be removed |
| Checkout | Verify successful order completion |

**Total automated test cases: 6**

## Application Under Test

SauceDemo

https://www.saucedemo.com/

Test credentials:

- Username: `standard_user`
- Password: `secret_sauce`

## Installation and Setup

### Prerequisites

- Java JDK 17
- Apache Maven
- Google Chrome
- Git
- Docker Desktop (for Docker execution)

### Clone the Repository

```bash
git clone https://github.com/mallikarjuna2410/selenium-automation-framework-2026.git
```

### Navigate to Project

```bash
cd selenium-automation-framework-2026
```

## Local Browser Execution

Run the complete test suite using your local Chrome browser:

```bash
mvn clean test
```

Selenium Manager handles browser driver setup.

## Docker Selenium Grid Integration

This framework supports remote browser execution using Docker Selenium Grid.

The Selenium Chrome container provides a browser environment isolated from the host machine.

### Start Selenium Grid

Make sure Docker Desktop is running.

```bash
docker compose up -d
```

### Verify Selenium Grid

```bash
curl.exe http://localhost:4444/status
```

The Grid should report:

```json
{
  "value": {
    "ready": true
  }
}
```

### Execute Tests Using Docker Chrome

In PowerShell:

```powershell
$env:SELENIUM_REMOTE_URL="http://127.0.0.1:4444"
mvn clean test
```

The framework connects to Selenium Grid using RemoteWebDriver and executes tests inside the Docker Chrome container.

### Stop Selenium Grid

```bash
docker compose down
```

## Execution Modes

The framework supports two execution environments.

| Execution Mode | Browser | Configuration |
|---|---|---|
| Local | Windows Chrome | Default |
| Remote | Docker Chrome | SELENIUM_REMOTE_URL |

This allows developers to switch between local and containerized browser execution without modifying the test classes.

## Test Reporting

The framework uses ExtentReports to generate an HTML execution report.

Report location:

```text
reports/ExtentReport.html
```

The report includes:

- Test execution status
- Passed and failed test cases
- Execution details
- Failure information
- Screenshots attached to failed tests

## Screenshot Capture

The framework automatically captures screenshots when a test fails.

Screenshots are saved in:

```text
screenshots/
```

## Continuous Integration – GitHub Actions

This project integrates GitHub Actions to automatically execute Selenium tests.

The workflow is triggered when:

- Code is pushed to the main branch.
- A pull request targets the main branch.
- The workflow is manually triggered.

CI execution includes:

1. Repository checkout.
2. Java 17 environment setup.
3. Maven test execution.
4. HTML reports and screenshots uploaded as workflow artifacts.

Workflow location:

```text
.github/workflows/selenium-tests.yml
```

## Test Execution Results

The framework has been successfully tested in both local and Docker environments.

| Environment | Tests | Passed | Failed | Result |
|---|---:|---:|---:|---|
| Local Chrome | 6 | 6 | 0 | SUCCESS |
| Docker Selenium Grid | 6 | 6 | 0 | SUCCESS |

**Latest verified local execution: BUILD SUCCESS**

**Latest verified Docker execution: BUILD SUCCESS**

## Design Pattern

The framework follows the **Page Object Model (POM)** design pattern.

Each application page has a dedicated Java class containing its web elements and page-related actions.

This improves:

- Code reusability
- Maintainability
- Readability
- Separation of test logic and page logic

## Future Enhancements

- Cross-browser testing
- Parallel test execution
- Selenium Grid multi-browser support
- Advanced test data management
- Additional end-to-end scenarios

## Author

**Mallikarjuna M**

B.Tech – Artificial Intelligence

GitHub: https://github.com/mallikarjuna2410

---

*Developed as a hands-on Selenium automation project demonstrating browser automation, Docker integration, remote execution, and continuous integration.*