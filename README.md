# Selenium Automation Framework

A Java-based test automation framework built using Selenium WebDriver, TestNG, and Maven to automate end-to-end testing of the SauceDemo e-commerce application.

The framework follows the Page Object Model (POM) design pattern and includes automated test execution, assertions, HTML reporting, failure screenshots, and continuous integration using GitHub Actions.

## Project Overview

This project automates important e-commerce application workflows, including user authentication, product browsing, shopping cart operations, and checkout.

It is designed to demonstrate practical skills in test automation, framework development, test reporting, and CI integration.

## Features

- Automated login testing (valid and invalid credentials)
- Product listing and price verification
- Add-to-cart functionality
- Remove-from-cart functionality
- End-to-end checkout testing
- Page Object Model (POM) architecture
- TestNG assertions and test execution
- ExtentReports HTML test reporting
- Automatic screenshots on test failures
- Maven-based test execution
- GitHub Actions CI pipeline
- Headless Chrome execution in CI environments

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test framework |
| Maven | Build and dependency management |
| ExtentReports | HTML test reporting |
| ChromeDriver | Browser automation |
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
| Add to Cart | Verify that products can be added |
| Remove from Cart | Verify that products can be removed |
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

Install the following:

- Java JDK 17
- Apache Maven
- Google Chrome
- Git

### Clone the Repository

```bash
git clone https://github.com/mallikarjuna2410/selenium-automation-framework-2026.git
```

### Navigate to Project

```bash
cd selenium-automation-framework-2026
```

### Execute Automated Tests

```bash
mvn clean test
```

Maven automatically downloads the required dependencies and executes the TestNG test suite.

Selenium Manager handles the browser driver setup.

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

GitHub Actions workflow:

```text
.github/workflows/selenium-tests.yml
```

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
- Docker-based Selenium execution
- Advanced test data management
- Additional end-to-end scenarios

## Author

**Mallikarjuna M**

B.Tech – Artificial Intelligence

GitHub: https://github.com/mallikarjuna2410

---

*Developed as a hands-on Selenium WebDriver automation project to demonstrate software testing and continuous integration skills.*