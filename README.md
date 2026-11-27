# BStackDemoAutomation

## Selenium Automation Testing Framework for BrowserStack Demo Store

---

## 1. Project Overview

BStackDemoAutomation is a Java-based Selenium automation testing framework developed for the BrowserStack Demo e-commerce application.

The project automates major e-commerce functionalities, including:

- User Login and Authentication
- Product Listing and Product Details
- Product Price Sorting
- Add to Cart
- Multiple Product Selection
- Remove Products from Cart
- Cart Quantity Validation
- Checkout Process
- Order Placement
- Negative Scenario Validation

The framework follows the **Page Object Model (POM)** design pattern to provide reusable, maintainable, and organised automation code.

**Application Under Test:** https://bstackdemo.com/

**Project Name:** BStackDemoAutomation

**Project Domain:** E-Commerce

---

## 2. Technologies and Tools Used

| Technology / Tool | Version / Purpose |
|---|---|
| Java | 11 |
| Selenium WebDriver | 4.25.0 |
| TestNG | 7.10.2 |
| Maven | Build and dependency management |
| ExtentReports | 5.1.2 |
| IntelliJ IDEA | Development IDE |
| Google Chrome | Browser |
| ChromeDriver | Browser automation |
| Git | Version control |
| GitHub | Source code repository |

---

## 3. Framework Architecture

This project follows the **Page Object Model (POM)** architecture.

The framework is divided into the following components:

### A. Base Layer

Contains the common test setup and teardown operations.

- `BaseTest.java`
  - Loads application configuration.
  - Initialises the WebDriver.
  - Launches the application.
  - Closes the browser after test execution.

### B. Page Object Layer

Contains application page classes and reusable web element interactions.

- `LoginPage.java`
- `ProductPage.java`
- `CartPage.java`
- `CheckoutPage.java`

### C. Utility Layer

Contains reusable framework utilities.

- `ConfigReader.java` – Reads application configuration properties.
- `WaitUtils.java` – Provides reusable wait functionality.
- `WebDriverFactory.java` – Creates and configures WebDriver instances.

### D. Test Layer

Contains TestNG test classes for different application functionalities.

- `LoginTest.java`
- `AddToCartTest.java`
- `CheckoutTest.java`
- `ProductSortingTest.java`

### E. Reporting Layer

- `ExtentReportListener.java`

Integrates TestNG execution with ExtentReports and generates an HTML execution report.

---

## 4. Complete Project Directory Structure

```text
BStackDemoAutomation/
│
├── Screenshots/
│   ├── ApplicationDashboard.png
│   └── ExtentReport.png
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── org.example/
│   │   │   ├── pages/
│   │   │   │   ├── CartPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   └── ProductPage.java
│   │   │   └── utils/
│   │   │       ├── ConfigReader.java
│   │   │       ├── WaitUtils.java
│   │   │       └── WebDriverFactory.java
│   │   └── resources/
│   │       └── config.properties
│   │
│   └── test/
│       └── java/
│           ├── base/
│           │   └── BaseTest.java
│           ├── listeners/
│           │   └── ExtentReportListener.java
│           └── tests/
│               ├── AddToCartTest.java
│               ├── CheckoutTest.java
│               ├── LoginTest.java
│               └── ProductSortingTest.java
│
├── .gitignore
├── pom.xml
├── README.md
└── testng.xml
```

*Note: Generated folders such as `target`, `reports`, and local driver files may be excluded from Git using `.gitignore`.*

---

## 5. Automated Test Scenarios

The framework covers eight main assignment test cases and three supplementary test scenarios.

### A. Login Module

| Test Case ID | Test Scenario | Expected Result |
|---|---|---|
| TC_001 | Login with valid credentials | User should log in successfully |
| TC_002 | Login with invalid credentials | Invalid username validation should be displayed |
| TC_003 | Login with empty username and password | Login validation message should be displayed |

### B. Shopping Cart Module

| Test Case ID | Test Scenario | Expected Result |
|---|---|---|
| TC_004 | Add a single product to cart | One product should be displayed in cart |
| TC_005 | Add multiple products to cart | Cart count should match the number of products |
| TC_006 | Remove a product from cart | Product should be removed and cart count should become zero |

### C. Checkout Module

| Test Case ID | Test Scenario | Expected Result |
|---|---|---|
| TC_007 | Place order with valid shipping details | Order should be placed successfully |
| TC_008 | Checkout without adding products | Checkout button should not be displayed |

### D. Supplementary Test Scenarios

| Test Scenario | Expected Result |
|---|---|
| Login with locked user | Locked account validation message should be displayed |
| Sort products from lowest to highest price | Products should appear in ascending price order |
| Sort products from highest to lowest price | Products should appear in descending price order |

---

## 6. Application Login Credentials

**Application URL:** https://bstackdemo.com/

Valid test credentials:

| Field | Value |
|---|---|
| Username | `demouser` |
| Password | `testingisfun99` |

These credentials are used for the valid login and subsequent functional test scenarios.

---

## 7. Configuration Management

Application configuration is maintained in:

`src/main/resources/config.properties`

The configuration file contains settings such as:

- Application URL
- Browser name
- Login username
- Login password
- Implicit wait
- Explicit wait

Configuration values are loaded using `ConfigReader.java`.

**Note:** Avoid committing real or private credentials to a public GitHub repository. Use appropriate test credentials and externalise sensitive values where necessary.

---

## 8. Prerequisites

Before executing the framework, ensure the following are installed:

1. Java JDK 11 or later.
2. IntelliJ IDEA.
3. Apache Maven.
4. Google Chrome browser.
5. Compatible ChromeDriver, if using the locally configured driver.
6. Git, if cloning or managing the repository.

---

## 9. How to Execute the Automation Tests

### Method 1: Execute Using TestNG XML

1. Open the project in IntelliJ IDEA.
2. Allow Maven to resolve project dependencies.
3. Open the root-level `testng.xml` file.
4. Right-click inside the file.
5. Select **Run 'testng.xml'**.
6. Monitor the TestNG console for execution results.

### Method 2: Execute Using Maven

Open the terminal in the project root directory and execute:

```bash
mvn clean test
```

Maven will clean the previous build output, compile the project, and execute the configured TestNG test suite through Surefire.

---

## 10. ExtentReports – HTML Execution Report

The framework integrates ExtentReports to generate an interactive HTML test execution report.

**Report File:**

`reports/ExtentReport.html`

The report provides:

- Test case names and descriptions.
- Execution start and end timestamps.
- Individual test execution status.
- Passed and failed test details.
- Execution duration.
- Test execution information.

### How to View the Report

1. Execute the TestNG suite.
2. Open the project `reports` folder.
3. Locate `ExtentReport.html`.
4. Open the file in Google Chrome or another web browser.

---

## 11. Latest Verified Test Execution Summary

The complete TestNG suite was successfully executed on **26 November 2026**.

| Execution Metric | Result |
|---|---:|
| Total Test Executions | 33 |
| Passed | 33 |
| Failed | 0 |
| Skipped | 0 |
| Pass Percentage | 100% |

**Execution Status:** All 33 reported test executions passed successfully.

---

## 12. Project Screenshots

### A. Application Dashboard

The following screenshot shows the BrowserStack Demo application used for automation testing.

![Application Dashboard](Screenshots/ApplicationDashboard.png)

### B. ExtentReports HTML Execution Report

The following screenshot shows the ExtentReports execution report generated by the automation framework.

![Extent Report](Screenshots/ExtentReport.png)

---

## 13. Key Framework Features

- Page Object Model (POM) architecture.
- Reusable page classes and methods.
- Selenium WebDriver automation.
- TestNG test execution and assertions.
- Maven dependency management.
- Explicit waits for synchronisation.
- Centralised configuration management.
- WebDriver factory implementation.
- ExtentReports HTML reporting.
- Positive and negative test scenarios.
- Product price sorting validation.
- Shopping cart quantity verification.
- Checkout and order confirmation validation.

---

## 14. Version Control and GitHub Repository

The project uses Git for source code version control and GitHub for repository hosting.

**Current Git Branch:** `master`

**GitHub Repository:**  
https://github.com/Anjali30012002/BStackDemoAutomation

The repository contains the automation framework source code, Maven configuration, TestNG suite configuration, README documentation, and project screenshots.

---

## 15. Project Outcome

The BStackDemoAutomation project demonstrates the implementation of a structured Selenium automation framework using Java, TestNG, Maven, and Page Object Model.

It automates essential e-commerce workflows and provides HTML test execution reporting through ExtentReports.

The latest reported complete test suite execution achieved:

**33 Passed | 0 Failed | 0 Skipped**

---

## 16. Author and Project Information

| Field | Details |
|---|---|
| Project Name | BStackDemoAutomation |
| Project Type | Selenium Automation Framework |
| Application Domain | E-Commerce |
| Programming Language | Java |
| Automation Tool | Selenium WebDriver |
| Test Framework | TestNG |
| Build Tool | Maven |
| Reporting Tool | ExtentReports |
| Design Pattern | Page Object Model (POM) |
| Version Control | Git |
| Repository Platform | GitHub |